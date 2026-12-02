import os
from collections import Counter
from collections.abc import KeysView


def choose_next(remaining: KeysView[str], path: str, prev: str) -> str:
    if prev in remaining:
        return prev

    while True:
        candidate_idx: int = (prev_idx - 1
                         if (prev_idx := path.index(prev)) > 0
                         else len(path) - 1)

        if (next := path[candidate_idx]) in remaining:
            return next
        prev = next


def calc_distance(path: str, prev: str, next: str) -> int:
    if (prev_idx := path.index(prev)) < (next_idx := path.index(next)):
        return next_idx - prev_idx
    return (len(path) - path.index(prev)) + path.index(next)


def main() -> None:
    try:
        with open(
            os.path.join(os.path.dirname(__file__), "input.txt"), "r"
        ) as fd:
            content: str = fd.read()
    except OSError as e:
        print(e)
        return

    path = "roygbv"
    prev = path[0]
    distance = 0

    for next in content:
        distance += calc_distance(path, prev, next)
        prev = next

    print(f"distance: {distance}")

    counter = Counter(content)
    prev = path[0]
    new_path = ""
    distance = 0
    while counter:
        remaining: KeysView[str] = counter.keys()
        next = choose_next(remaining, path, prev)
        new_path += next
        distance += (
            len(path) * (counter[next] - 1) + calc_distance(path, prev, next)
            )
        prev = next
        del counter[prev]

    print(f"path: {new_path}, distance: {distance}")


if __name__ == "__main__":
    main()
