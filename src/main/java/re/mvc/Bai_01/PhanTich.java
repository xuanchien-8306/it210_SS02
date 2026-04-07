//1. Lỗi trong MyWebAppInitializer.java
// Code gây lỗi:
//@Override
//protected String[] getServletMappings() {
//    return new String[] { "/api/*" };
//}

// Phân tích:
//DispatcherServlet chỉ xử lý các URL match với mapping này.
// Với: "/api/*"
// → Nó chỉ nhận request dạng: /api/anything
// Request thực tế:
//http://localhost:8080/demo/welcome
// → URL này KHÔNG match /api/*
// Hệ quả:
//Request không đi qua DispatcherServlet
//Tomcat xử lý trực tiếp
//Không có resource vật lý /welcome
//→ HTTP 404 (Not Found)

// Kết luận:
//DispatcherServlet hiện tại đang nghe: /api/*
//→ nên /welcome bị bỏ qua hoàn toàn

//2. Lỗi trong WebConfig.java
// Code gây lỗi:
//@ComponentScan(basePackages = "com.demo.service")

// Phân tích bản chất
//Spring tìm Controller thông qua:
// @ComponentScan + @Controller
// Nhưng hiện tại:
//Bạn chỉ scan:
//com.demo.service
//Trong khi Controller nằm ở: com.demo.controller
// Hệ quả:
//Spring không tạo bean WelcomeController
//HandlerMapping không có mapping /welcome
//Khi request vào:
//DispatcherServlet → HandlerMapping
//→ Không tìm thấy handler
//→  HTTP 404 (No mapping found)

//3. Tổng hợp
// Nếu chỉ sửa lỗi mapping (/api/* → /) mà KHÔNG sửa ComponentScan?
// Câu trả lời:  VẪN FAIL
// Luồng thực tế:
// Sau khi sửa: "/"
// → Request /welcome đã vào được DispatcherServlet
// Nhưng:
//Không có Controller bean
//Không có mapping /welcome
// Kết quả:
//No mapping found for HTTP request
//→  vẫn 404 (ở tầng Spring)

// Kết luận:
//Phải sửa CẢ 2 lỗi thì hệ thống mới chạy
