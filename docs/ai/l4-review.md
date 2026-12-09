# Review of docs/ai/l4-testcases.md
Reviewers: <6810301005-creator> and <backdawnx>. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 22: `TC-14 | isAllowed | 1968-11-01, null | false | BV on start RT1` | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` ร่างคาดเดา `false` | แก้ contract แล้วเก็บ |
| 24: `TC-16 | isAllowed | 1968-11-01, PG | true | BV on start RT2 (PG)` | บรรทัด 24 ถึง 27 (`TC-16` ถึง `TC-19`) ซ้ำ partition มี rating | ตัด |
| 34: `TC-26 | isAllowed | null, G | NullPointerException | DP3 with a rating present` | แม้มี rating ต้อง throw `NullPointerException` ตาม `@throws` | เก็บ |
| ไม่มี (ส่วนที่ 3 บรรทัด 58 ถึง 77) | ส่วนที่ 3 ของร่างไม่มีกรณี `isAllowed` เมื่อวันเริ่มกฎ (`1968-11-01`) และไม่มี rating | เพิ่ม (`@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` จึงเป็นกรณีที่ contract ไม่ตัดสิน) |

Kept: TC-26 ตรวจกรณี `releaseDate` เป็น `null` แต่มี `rating` (`G`) แล้วคาดว่าจะโยน `NullPointerException` ได้ถูกต้องตาม `@throws` ของ `isAllowed`
Counts: แก้ 1 ตัด 1 เพิ่ม 1 เก็บ 1
Contract changed: `@return` ของ `isAllowed` (เพิ่ม `if and only if` เพื่อสัญญากรณี `false` ด้วย)