package nhom3.nguyenduytai.services;

import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import nhom3.nguyenduytai.entities.Order;
import nhom3.nguyenduytai.entities.OrderDetail; // Đảm bảo đã import đúng entity này
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class InvoiceService {

    public byte[] createInvoicePdf(String customerName, Order order) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            PdfWriter writer = new PdfWriter(out);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Cấu hình Font để đọc được tiếng Việt (Sử dụng font hệ thống hoặc file .ttf)
            // Nếu chạy trên Windows, bạn có thể dùng đường dẫn sau:
            String fontPath = "C:/Windows/Fonts/arial.ttf"; 
            PdfFont font = PdfFontFactory.createFont(fontPath, com.itextpdf.io.font.PdfEncodings.IDENTITY_H);
            document.setFont(font);

            // Tiêu đề
            document.add(new Paragraph("HÓA ĐƠN BÁN HÀNG")
                    .setBold().setFontSize(20)
                    .setTextAlignment(TextAlignment.CENTER));
            
            document.add(new Paragraph("Khách hàng: " + customerName));
            document.add(new Paragraph("Mã đơn hàng: #" + order.getId()));
            document.add(new Paragraph("Ngày đặt: " + order.getOrderDate()));

            // Tạo bảng 4 cột
            Table table = new Table(new float[]{3, 1, 2, 2});
            table.useAllAvailableWidth(); // Mở rộng bảng hết chiều ngang trang

            table.addCell("Tên sách");
            table.addCell("SL");
            table.addCell("Đơn giá");
            table.addCell("Tổng");

            // Duyệt danh sách chi tiết đơn hàng
            if (order.getOrderDetails() != null && !order.getOrderDetails().isEmpty()) {
                for (OrderDetail detail : order.getOrderDetails()) {
                    table.addCell(detail.getBook().getTitle());
                    table.addCell(String.valueOf(detail.getQuantity()));
                    table.addCell(String.format("%,.0f đ", detail.getPrice()));
                    table.addCell(String.format("%,.0f đ", detail.getQuantity() * detail.getPrice()));
                }
            } else {
                table.addCell("Không có dữ liệu");
                table.addCell("-");
                table.addCell("-");
                table.addCell("-");
            }

            document.add(table);
            
            // Tổng cộng
            document.add(new Paragraph("\nTổng thanh toán: " + String.format("%,.0f VND", order.getTotalAmount()))
                    .setBold()
                    .setTextAlignment(TextAlignment.RIGHT));

            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return out.toByteArray();
    }
}