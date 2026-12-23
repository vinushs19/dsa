# pip install pyautogui keyboard

import time
import threading
import pyautogui
import keyboard

# --- CONFIGURATION ---
TEXT_FILE = "text.txt"     # File containing the text to type
TYPING_INTERVAL = 0.03     # Seconds between each keystroke (lower = faster)
START_STOP_KEY = "f6"      # Hotkey to start or pause typing
EXIT_KEY = "esc"           # Hotkey to completely stop the program

# --- STATE VARIABLES ---
is_typing = False
stop_program = False

def read_text():
    try:
        with open(TEXT_FILE, "r", encoding="utf-8") as f:
            return f.readlines()
    except FileNotFoundError:
        print(f"Error: '{TEXT_FILE}' not found. Create it in the same folder as this script.")
        return []

def toggle_typing():
    global is_typing
    is_typing = not is_typing
    state = "STARTED" if is_typing else "PAUSED"
    print(f"\n[Status]: Typing {state}")

def quit_program():
    global stop_program, is_typing
    is_typing = False
    stop_program = True
    print("\n[Status]: Exiting program...")

def typer_worker():
    global is_typing, stop_program
    lines = read_text()
    if not lines:
        return

    print(f"Loaded {len(lines)} lines from '{TEXT_FILE}'.")
    print(f"Click your target window and press [{START_STOP_KEY.upper()}] to start/pause, or [{EXIT_KEY.upper()}] to quit.")

    line_idx = 0
    char_idx = 0

    while not stop_program:
        if is_typing and line_idx < len(lines):
            current_line = lines[line_idx].rstrip("\n")

            if char_idx < len(current_line):
                pyautogui.write(current_line[char_idx], interval=0)
                char_idx += 1
                time.sleep(TYPING_INTERVAL)
            else:
                pyautogui.press("enter")
                line_idx += 1
                char_idx = 0
                time.sleep(TYPING_INTERVAL)

            # Stop automatically when finished
            if line_idx >= len(lines):
                is_typing = False
                line_idx = 0
                char_idx = 0
                print("\n[Status]: Finished typing! Press F6 to type again or ESC to exit.")
        else:
            time.sleep(0.1)

if __name__ == "__main__":
    # Disable PyAutoGUI's default 0.1s pause after every call for smooth speed control
    pyautogui.PAUSE = 0
    # Keep fail-safe enabled (move mouse to top-left corner to abort immediately)
    pyautogui.FAILSAFE = True

    # Register global hotkeys
    keyboard.add_hotkey(START_STOP_KEY, toggle_typing)
    keyboard.add_hotkey(EXIT_KEY, quit_program)

    # Run the typing loop in a background thread
    worker = threading.Thread(target=typer_worker, daemon=True)
    worker.start()

    # Keep main thread alive until ESC is pressed
    while not stop_program:
        time.sleep(0.1)
