# Review of docs/ai/l4-testcases.md
Reviewers: memomml and fujimoto301. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| L9 TC-01: `requiresRating(1950-06-15) -> false` | ซ้ำ partition RP1 (ก่อนวันขอบ) กับ TC-02 ที่เป็นค่าขอบ | ตัด |
| L10 TC-02: `requiresRating(1968-10-31) -> false` | ค่าขอบก่อนวันเริ่ม 1 วัน ตรง `@return` ของ `requiresRating` | เก็บ |
| L11 TC-03: `requiresRating(1968-11-01) -> true` | ค่าขอบวันเริ่มกฎพอดี ตรง `@return` ของ `requiresRating` | เก็บ |
| L12 TC-04: `requiresRating(1968-11-02) -> true` | ซ้ำ partition RP2 กับ TC-05 และไม่ใช่ค่าขอบของกฎ | ตัด |
| L13 TC-05: `requiresRating(1994-09-10) -> true` | ค่ากลางใน partition หลังวันขอบ ช่วยจับโค้ดที่เทียบแค่วันเดียว | เก็บ |
| L14 TC-06: `requiresRating(1900-01-01) -> false` | ซ้ำ partition RP1 กับ TC-02 และกฎปี 1930 เป็นของ `Movie` | ตัด |
| L15 TC-07: `requiresRating(LocalDate.MIN) -> false` | ค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| L16 TC-08: `requiresRating(LocalDate.MAX) -> true` | ค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| L17 TC-09: `requiresRating(null) -> NullPointerException` | ครอบคลุม partition RP3 ตรง `@throws` | เก็บ |
| L18 TC-10: `isAllowed(1950-06-15, null) -> true` | ซ้ำ partition DP1×RT1 กับ TC-12 | ตัด |
| L19 TC-11: `isAllowed(1950-06-15, G) -> true` | ซ้ำ partition DP1×RT2 กับ TC-13 | ตัด |
| L20 TC-12: `isAllowed(1968-10-31, null) -> true` | ค่าขอบก่อนวันเริ่ม × ไม่มี rating ตรง `@return` | เก็บ |
| L21 TC-13: `isAllowed(1968-10-31, NC-17) -> true` | ค่าขอบก่อนวันเริ่ม × มี rating ตรง `@return` | เก็บ |
| L22 TC-14: `isAllowed(1968-11-01, null) -> false` | `@return` เดิมเขียนแค่ `true if` ยังไม่ได้สัญญากรณี `false` ร่างคาดเดาโดยไม่ระบุ | แก้: แก้ `@return` ของ `isAllowed` เป็น `if and only if` แล้วเก็บ |
| L23 TC-15: `isAllowed(1968-11-01, G) -> true` | ค่าขอบวันเริ่ม × มี rating ตรง `@return` (ใช้เป็นตัวแทน RT2) | เก็บ |
| L24 TC-16: `isAllowed(1968-11-01, PG) -> true` | ซ้ำ partition DP2×RT2 กับ TC-15 เพราะ contract ดูเฉพาะมี rating หรือไม่ | ตัด |
| L25 TC-17: `isAllowed(1968-11-01, PG-13) -> true` | ซ้ำ partition DP2×RT2 กับ TC-15 | ตัด |
| L26 TC-18: `isAllowed(1968-11-01, R) -> true` | ซ้ำ partition DP2×RT2 กับ TC-15 | ตัด |
| L27 TC-19: `isAllowed(1968-11-01, NC-17) -> true` | ซ้ำ partition DP2×RT2 กับ TC-15 | ตัด |
| L28 TC-20: `isAllowed(1968-11-02, null) -> false` | ซ้ำ partition DP2×RT1 กับ TC-14 | ตัด |
| L29 TC-21: `isAllowed(1994-09-10, PG-13) -> true` | ซ้ำ partition DP2×RT2 กับ TC-15 | ตัด |
| L30 TC-22: `isAllowed(2026-11-24, null) -> false` | ซ้ำ partition DP2×RT1 กับ TC-14 | ตัด |
| L31 TC-23: `isAllowed(1900-01-01, null) -> true` | ซ้ำ partition DP1×RT1 กับ TC-12 | ตัด |
| L32 TC-24: `isAllowed(LocalDate.MAX, null) -> false` | ค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| L33 TC-25: `isAllowed(null, null) -> NullPointerException` | ครอบคลุม partition DP3 ตรง `@throws` | เก็บ |
| L34 TC-26: `isAllowed(null, G) -> NullPointerException` | ครอบคลุม DP3 เมื่อมี rating ด้วย ช่วยจับ bug ที่ลัดวงจรก่อนตรวจ null | เก็บ |
| L35 TC-27: `MPAA_START -> 1968-11-01` | เป็นค่าคงที่ ไม่ใช่ method ตามที่ prompt ขอ และทดสอบผ่านค่าขอบอยู่แล้ว | ตัด |
| L44: `Boundary values: 1968-10-31, 1968-11-01, 1968-11-02` | `1968-11-02` ไม่ใช่ค่าขอบของกฎ ควรเหลือแค่สองวันขอบและใช้ค่ากลางแยก | แก้: เหลือค่าขอบ `1968-10-31` กับ `1968-11-01` |
| L45: `Extra extremes: LocalDate.MIN and LocalDate.MAX` | เป็นค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| L54: `RT2: ... used all five constants` | ขัดหลัก equivalence partition ที่ใช้ตัวแทนเดียวต่อ partition | ตัด |
| L55: `DP2×RT1 -> false` | contract เดิมของ `isAllowed` ยังไม่ได้สัญญากรณี `false` | แก้: แก้ `@return` ของ `isAllowed` ให้สัญญากรณี `false` ด้วย |
| L56: `Boundary values: date 1968-10-31, 1968-11-01, 1968-11-02` | รวม `1968-11-02` เป็นค่าขอบเกินจำเป็น | ตัด |
| L61 Undecided 1: ความเหมาะสมของ rating เฉพาะวัน | ถูกต้องตาม contract ที่ตรวจเฉพาะการมี rating | เก็บ |
| L62 Undecided 2: หนังปี 1900 ในระบบใหญ่ | ถูกต้อง กฎปี 1930 เป็นหน้าที่ของ `Movie` ไม่ใช่ `ReleasePolicy` | เก็บ |
| L63 Undecided 3: วันฉายในอนาคต | ถูกต้อง contract ไม่จำกัดวันในอนาคต | เก็บ |
| L64 Undecided 4: constructor เป็น private หรือไม่ | ไม่ใช่พฤติกรรม black-box ของเมธอดที่ทดสอบ | ตัด |
| L65 Undecided 5: exception อื่นนอกจาก NullPointerException | ถูกต้อง contract ระบุเฉพาะ `NullPointerException` | เก็บ |
| L66 Undecided 6: concurrency / thread-safety | เกินขอบเขต black-box test ของเมธอด pure ที่ไม่มีสถานะ | ตัด |
| L67 Undecided 7: เปลี่ยน `MPAA_START` ด้วย reflection | นอกขอบเขต black-box testing | ตัด |
| L68 Undecided 8: ความถูกต้องทางประวัติศาสตร์ของ 1968-11-01 | ถูกต้อง ยึด contract เป็น oracle | เก็บ |
| L71 Assumption 1: Javadoc เป็น oracle เดียว | สอดคล้องกับ black-box testing จาก contract | เก็บ |
| L72 Assumption 2: `Rating` มี 5 ค่าและไม่เป็น null | ตรงตามข้อมูลใน prompt | เก็บ |
| L73 Assumption 3: `LocalDate` ใช้ ISO calendar ไม่มี time zone | ตรงตามชนิดข้อมูล `java.time.LocalDate` | เก็บ |
| L74 Assumption 4: `rating == null` หมายถึงไม่มี rating | ตรงตาม `@param rating` ใน contract | เก็บ |
| L75 Assumption 5: เมธอดไม่มี side effect | ตรงตาม Javadoc ของ class ที่ระบุว่าเป็น pure functions | เก็บ |
| L76 Assumption 6: แต่ละการเรียกอิสระต่อกัน | ตรงตาม Javadoc ของ class ที่ระบุว่าไม่มี state | เก็บ |
| L77 Assumption 7: กฎปี 1930 อยู่นอกขอบเขต class นี้ | ตรงตาม Javadoc ของ class ที่มอบให้ `Movie` | เก็บ |
| (ไม่มีในร่าง) ค่าขอบกฎปี 1930 (`1929-12-31`, `1930-01-01`) และช่องโหว่ `@return` ของ `isAllowed` | ร่างไม่ได้ระบุว่า `@return` ของ `isAllowed` ขาดกรณี `false` และต้องส่งต่อค่าขอบปี 1930 ไปทดสอบใน `MovieTest` | เพิ่ม: บันทึกส่งต่อค่าขอบปี 1930 ไปที่ `MovieTest` ในโจทย์ 4a |

Kept: TC-26 (`isAllowed(null, G) -> NullPointerException`) เพราะตรวจจับกรณีที่โค้ดเช็ค `rating != null ||` ลัดวงจรก่อนตรวจ `releaseDate == null` ซึ่งตรงกับ `@throws NullPointerException` ของ contract
Counts: แก้ 3 ตัด 23 เพิ่ม 1 เก็บ 21
Contract changed: ReleasePolicy.java `@return` ของ `isAllowed` แก้จาก `true if` เป็น `true if and only if` เพื่อสัญญากรณี `false` ด้วย
