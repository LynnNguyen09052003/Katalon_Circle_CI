import argparse
from pathlib import Path
import xml.etree.ElementTree as ET


parser = argparse.ArgumentParser(description="Select one group of cases in the CI checkout.")
parser.add_argument("part", choices=("first", "second"))
args = parser.parse_args()

suite_path = Path("katalon_pttkpm/Test Suites/TS_Full_180_SystemSuite.ts")
suite = ET.parse(suite_path)
root = suite.getroot()
case_links = root.findall("testCaseLink")

# Start the second job with the export tests, which create their own stock.
split_at = next(
    (index for index, link in enumerate(case_links)
     if link.findtext("testCaseId", "").startswith("Test Cases/Exports/TC_086_")),
    0,
)
if not split_at:
    parser.error("Could not split the full suite before TC_086")

selected, excluded = case_links[:split_at], case_links[split_at:]
if args.part == "second":
    selected, excluded = excluded, selected

for link in excluded:
    root.remove(link)

suite.write(suite_path, encoding="UTF-8", xml_declaration=True)
print(f"Katalon suite {args.part}: {len(selected)} test case links")
