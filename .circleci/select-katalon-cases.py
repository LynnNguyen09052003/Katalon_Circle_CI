import argparse
from pathlib import Path
import xml.etree.ElementTree as ET


PART_COUNT = 6

parser = argparse.ArgumentParser(description="Select one group of cases in the CI checkout.")
parser.add_argument("part", type=int, choices=range(1, PART_COUNT + 1))
args = parser.parse_args()

suite_path = Path("katalon_pttkpm/Test Suites/TS_Full_180_SystemSuite.ts")
suite = ET.parse(suite_path)
root = suite.getroot()
case_links = root.findall("testCaseLink")

if len(case_links) < PART_COUNT:
    parser.error(f"The suite must contain at least {PART_COUNT} test case links")

# Adjacent groups share a boundary and cover the full suite in its original order.
start = len(case_links) * (args.part - 1) // PART_COUNT
end = len(case_links) * args.part // PART_COUNT
for link in case_links[:start] + case_links[end:]:
    root.remove(link)

suite.write(suite_path, encoding="UTF-8", xml_declaration=True)
print(f"Katalon group {args.part}/{PART_COUNT}: cases {start + 1}–{end} ({end - start} test case links)")
