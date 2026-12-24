# Review of docs/ai/l3-draft.md

Reviewed by: 6810301005-creator and backdawnx (line by line, against docs/intent/movie-filter.md
and the customer proxy's answers).

Decision: แก้ (fix) / ตัด (cut) / เก็บ (keep). Problem types: customer did not ask /
answers for the customer / not testable / correct.

| Line | Text in draft | Problem | Decision |
|---|---|---|---|
| 14 | REQ-1: recognise exactly five ratings: G, PG, PG-13, R, NC-17 | correct: ตรงกับ Constraints ของ intent | เก็บ |
| 15 | REQ-2: a movie with any other rating value shall be rejected when added | customer did not ask: intent ไม่ได้พูดถึงการเพิ่มภาพยนตร์ | ตัด |
| 16 | REQ-3: filter returns every catalog movie whose rating equals that rating | correct: ตรงกับ Proposed outcome | เก็บ |
| 17 | REQ-4: result contains no movie whose rating differs from the selected one | correct: ผู้ใช้เห็นและทดสอบได้ | เก็บ |
| 18 | REQ-5: the filter operation shall accept exactly one rating per call | answers for the customer: ตอบ Open question เรื่องเลือกหลาย rating แทนลูกค้า และ per call เป็นคำของโค้ด | แก้เป็นคำถามถึง customer proxy: เลือกได้ครั้งละกี่ rating |
| 19 | REQ-6: unfiltered list ordered by release date, newest first | correct: ตรงกับ Proposed outcome | เก็บ |
| 20 | REQ-7: filtered list ordered newest first, same rule as REQ-6 | answers for the customer: intent พูดถึงลำดับของรายการทั้งหมดเท่านั้น | แก้เป็นคำถามถึง customer proxy: รายการที่กรองแล้วเรียงอย่างไร |
| 21 | REQ-8: equal release dates have a deterministic order | not testable: deterministic เป็นคำของโค้ด ลูกค้าไม่ได้ขอ | ตัด |
| 22 | REQ-9: no match returns an empty list and shall not throw an exception | answers for the customer: ตอบ Open question แทนลูกค้า และ exception เป็นคำของโค้ด | แก้เป็นคำถามถึง customer proxy: ไม่มีภาพยนตร์ที่ตรงแล้วผู้ใช้เห็นอะไร |
| 23 | REQ-10: invalid rating rejected with an error naming the five ratings | customer did not ask: ผู้ใช้เลือกจาก 5 rating ที่มีให้ | ตัด |
| 24 | REQ-11: filter shall not modify the catalog; same rating gives equal results | not testable: เป็นเงื่อนไขของโค้ด ผู้ใช้มองไม่เห็น | ตัด |
| 25 | REQ-12: no login, no personal data | correct: ตรงกับ Constraints ของ intent | เก็บ |
| 26 | REQ-13: in memory, plain Java, no database | customer did not ask: เป็นการตัดสินใจทางเทคนิคของทีม ไม่ใช่ความต้องการของลูกค้า | ตัด |
| 27 | REQ-14: result includes each movie's title, rating and release date | customer did not ask: intent ไม่ได้ระบุข้อมูลที่แสดง | ตัด |
| 37 | AC-1.1: selecting a rating returns only movies with that rating | correct: ผู้ใช้เห็นและทดสอบได้ | เก็บ |
| 38 | AC-1.2: every movie with the selected rating appears | correct: ผู้ใช้เห็นและทดสอบได้ | เก็บ |
| 39 | AC-1.3: value outside the five ratings rejected with an error | customer did not ask: ซ้ำกับ REQ-10 ที่ตัดแล้ว | ตัด |
| 40 | AC-1.4: no matching movie returns an empty result without an exception | answers for the customer: ตอบ Open question แทนลูกค้า | แก้เป็น Sad path ที่ customer proxy ยืนยัน: ผู้ใช้เห็นว่าไม่มีภาพยนตร์ |
| 41 | AC-1.5: the selection takes one call and needs no login | not testable: one call เป็นคำของโค้ด ส่วน no login ซ้ำกับ REQ-12 | ตัด |
|  | Story 3: Clear empty result | ไม่ใช่ story ใหม่ เป็นเงื่อนไขของ story ข้อที่ 1 | แก้เป็น Sad path ของ story ข้อที่ 1 |
|  | Section 4, assumptions 1 to 10 | answers for the customer: สมมติคำตอบที่ลูกค้ายังไม่ได้ให้ | แก้เป็นคำถามถึง customer proxy |
|  | Section 5: "Suitability is not the same as rating." | correct: ชี้ข้อจำกัดของการกรองด้วย rating ที่ลูกค้าควรรู้ | เก็บ |

เก็บ: REQ-3 และ REQ-4 เพราะตรงกับ Proposed outcome ของ intent และผู้ใช้ทดสอบได้ว่าเห็นเฉพาะภาพยนตร์ที่มี rating ที่เลือก
Counts: แก้ 6 ตัด 8 เก็บ 8
Customer proxy: เจ้าหน้าที่ห้องแล็บ (บทสมมติที่ทีมคิดขึ้นเองตามที่อาจารย์อนุญาต) ทีมยืนยันบัตรในบทนี้เมื่อ 2026-12-24
