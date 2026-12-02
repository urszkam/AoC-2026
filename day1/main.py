import math
import os
from collections import Counter


def main() -> None:
    try:
        with open(
            os.path.join(os.path.dirname(__file__), "input.txt"), "r"
        ) as fd:
            content: str = fd.read()
    except OSError as e:
        print(e)
        return

    content_split: list[str] = content.split("\n")
    counters: Counter = Counter(content_split)
    nums_sorted: list[tuple[str, int]] = counters.most_common()
    most: int = math.prod([int(num) for num, _ in nums_sorted[:3]])
    least: int = math.prod([int(num) for num, _ in nums_sorted[-3:]])

    print(f"most: {most}, least: {least}")


if __name__ == "__main__":
    main()
