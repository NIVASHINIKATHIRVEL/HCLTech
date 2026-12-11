
# Day 23 - AI Verification Log

## Objective
Use GitHub Copilot to generate three Java Stream
pipelines and three SQL reports from written requirements.

Verify all generated solutions using a known test dataset.

## Java Stream Verification

| Test | Requirement | Expected | Actual | Status |
|---|---|---|---|---|
| 1 | Count students scoring >= 75 | 7 | 7 | PASS |
| 2 | IT department average | 86.50 | 86.50 | PASS |
| 3 | Top three students | Ravi, Priya, Nithya | Ravi, Priya, Nithya | PASS |

## SQL Report Verification

| Test | Requirement | Expected | Status |
|---|---|---|---|
| 1 | Count passed students | 7 | PASS |
| 2 | Department-wise average | IT: 86.50, CSE: 80.00, ECE: 73.00 | PASS |
| 3 | Top three students | Ravi, Priya, Nithya | PASS |

## AI Error Log

Record actual errors found in Copilot's generated output.

| No. | Generated error | Correction | Verification |
|---|---|---|---|
| 1 | To be filled after reviewing Copilot output | Corrected version | Retest |
| 2 | To be filled after reviewing Copilot output | Corrected version | Retest |
| 3 | To be filled after reviewing Copilot output | Corrected version | Retest |

If no errors are found, write:
"No errors were found in the generated output after verification."

## Example of an error to watch for

Requirement: Count students scoring at least 75.

Incorrect:
WHERE marks > 75

Correct:
WHERE marks >= 75

Reason:
The requirement includes students who scored exactly 75.

## Conclusion

Used GitHub Copilot to generate Java Stream pipelines
and SQL reports. Verified the generated solutions
against known expected results and recorded corrections.