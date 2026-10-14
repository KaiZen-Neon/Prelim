from datetime import datetime
import math
import re


def parse_flexible_date(user_input: str) -> datetime.date:
    parts = re.sub(r"[^0-9]+", " ", user_input).strip().split(" ")

    match (len(parts) != 3):
        case True:
            raise ValueError(
                "Date format must include 3 groups of numbers (Month, Day, Year)."
            )

    try:
        month = int(parts[0])
        day = int(parts[1])
        year = int(parts[2])

        match (year < 100):
            case True:
                year += 2000

        return datetime(year, month, day).date()
    except Exception:
        raise ValueError(
            "Please enter a valid structural calendar date sequence."
        )


def main():
    while True:
        try:
            name = input("Please enter your name: ").strip()
            match (not name):
                case True:
                    raise ValueError("Name cannot be left empty.")
            match bool(re.match(r"^[a-zA-Z\s]+$", name)):
                case False:
                    raise ValueError(
                        "Name must only contain letters and spaces (no numbers or symbols)."
                    )
            break
        except ValueError as e:
            print(f"[Error] {e}\n")

    keep_running = True
    while keep_running:
        print(f"\n=== Welcome {name}! ===\n")

        total = 0
        read = 0
        today = datetime.now().date()
        issue = None
        due = None
        raw_issue_input = ""

        while True:
            try:
                total_str = input("How many pages does the book have? ").strip()
                match bool(re.match(r"^\d+$", total_str)):
                    case False:
                        raise ValueError(
                            "Total pages must be a positive whole number (no letters or decimals)."
                        )
                total = int(total_str)
                match (total <= 0):
                    case True:
                        raise ValueError("Total pages must be greater than 0.")
                break
            except ValueError as e:
                print(f"[Error] {e}\n")

        while True:
            try:
                read_str = input("How many pages have you read? ").strip()
                match bool(re.match(r"^\d+$", read_str)):
                    case False:
                        raise ValueError(
                            "Pages read must be a non-negative whole number (no letters or decimals)."
                        )
                read = int(read_str)
                match (read > total):
                    case True:
                        raise ValueError(
                            f"Pages read cannot be greater than the total book pages ({total})."
                        )
                break
            except ValueError as e:
                print(f"[Error] {e}\n")

        while True:
            try:
                raw_issue_input = input(
                    "Enter Issue Date (e.g., 10/08/26): "
                ).strip()
                issue = parse_flexible_date(raw_issue_input)
                break
            except ValueError as e:
                print(f"[Error] {e}\n")

        while True:
            try:
                raw_due_input = input(
                    f"Enter Due Date (e.g., must be after {raw_issue_input}): "
                ).strip()
                due = parse_flexible_date(raw_due_input)
                match (due < issue):
                    case True:
                        raise ValueError(
                            f"Due date cannot be before the issue date ({raw_issue_input})."
                        )
                break
            except ValueError as e:
                print(f"[Error] {e}\n")

        print("\n--- RESULTS ---")
        print(f"Today's Date: {today}")
        print(f"Issue Date: {issue}")
        print(f"Due Date: {due}")
        print(f"You have read {(read / total) * 100:.0f}% of the book.")

        match (due < today):
            case True:
                days_overdue = (today - due).days
                print(
                    f"STATUS: OVERDUE! This book is overdue by {days_overdue} day(s)."
                )
                print(
                    "You should read as much as possible to return it immediately."
                )
            case False:
                days_remaining = (due - today).days
                match (days_remaining > 0):
                    case True:
                        per_day = math.ceil((total - read) / days_remaining)
                    case False:
                        per_day = total - read
                print(
                    f"You have {days_remaining} days remaining to return the book."
                )
                print(f"You should read {per_day} pages per day.")

        choice = (
            input("\nDo you want to calculate another book? (y/n): ")
            .strip()
            .lower()
        )
        match choice:
            case "y" | "yes":
                print("\n--------------------------------------------------\n")
            case _:
                keep_running = False
                print(
                    f"\nThank you for using the Library System, {name}! Goodbye."
                )


match __name__:
    case "__main__":
        main()
