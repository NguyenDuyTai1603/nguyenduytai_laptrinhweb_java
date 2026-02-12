package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.Order;
import nhom3.nguyenduytai.services.OrderService; // Thêm import này
import nhom3.nguyenduytai.services.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @Autowired
    private OrderService orderService; // Đổi bookService thành orderService ở đây

    @GetMapping("/download/{orderId}")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long orderId) {
        // 1. Tìm đơn hàng trong DB thông qua orderService
        Order order = orderService.getOrderById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng với ID: " + orderId));
    
        // 2. Lấy tên khách hàng từ đối tượng Order
        String customerName = (order.getUser() != null) ? order.getUser().getUsername() : "Khách vãng lai";
    
        // 3. Tạo PDF
        byte[] pdfContent = invoiceService.createInvoicePdf(customerName, order);
    
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=invoice_" + orderId + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfContent);
    }
}