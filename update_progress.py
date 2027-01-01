import re
from pathlib import Path

readme = Path("README.md")
text = readme.read_text(encoding="utf-8")
done = 0

for day in range(1, 46):
    folder = Path(f"Day - {day:02d}")
    count = len(list(folder.rglob("*.java"))) if folder.is_dir() else 0
    done += count > 0

    def update(m):
        solved = str(count) if count else ""
        status = m[3].strip()
        if not count:
            status = "⬜"
        elif status != "🔁":  # keep a manual "solved later" mark
            status = "✅"
        return f"{m[1]} {solved} | {status} |"

    text = re.sub(
        rf"^(\| {day:02d} \|[^|]*\|[^|]*\|[^|]*\|)([^|]*)\|([^|]*)\|",
        update, text, flags=re.M)

text = re.sub(r"Progress-\d+%2F45", f"Progress-{done}%2F45", text)
readme.write_text(text, encoding="utf-8")
print(f"{done}/45 days")
