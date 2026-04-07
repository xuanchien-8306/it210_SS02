//        | # | Vị trí                                   | Loại vấn đề                        | Mô tả hậu quả                                                                                                 |
//        | - | ---------------------------------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------- |
//        | 1 | `<%! private int requestCounter = 0; %>` | **Race Condition + Shared State**  | Biến instance dùng chung cho tất cả request → nhiều user truy cập đồng thời sẽ bị sai dữ liệu (thread-unsafe) |
//        | 2 | `<% requestCounter++; %>`                | **Logic trong View (vi phạm MVC)** | View không được chứa logic xử lý → khó maintain, khó test                                                     |
//        | 3 | `<% List<Student> list = ... %>`         | **Scriptlet (Code smell)**         | JSP trở thành Java file → mất vai trò “View ngốc”                                                             |
//        | 4 | `<%= title %>`                           | **Expression cũ**                  | Nên dùng EL `${}` để clean code và dễ đọc                                                                     |
//        | 5 | `for (int i = 0; i < list.size(); i++)`  | **Business logic trong View**      | Vi phạm MVC → logic phải nằm ở Controller/Service                                                             |
//        | 6 | `<%= sv.getFullName() %>`                | **XSS (Security)**                 | Nếu dữ liệu từ user → có thể inject script                                                                    |
//        | 7 | `<%= sv.getScore()%>;`                   | **Syntax error (dư ;)**            | Render ra HTML sai                                                                                            |
//        | 8 | `<!-- comment -->`                       | **HTML comment**                   | Vẫn hiển thị ra client → lộ thông tin nội bộ                                                                  |
//        | 9 | Import trong JSP                         | **Tight coupling**                 | JSP phụ thuộc Java class → khó maintain                                                                       |
//

//TỔNG KẾT VI PHẠM
// Trang này vi phạm nghiêm trọng nguyên tắc:
// Thin View (View phải “ngu”)

//Hiện tại View đang làm:
//xử lý logic
//tính toán
//truy cập data
//→  sai kiến trúc MVC