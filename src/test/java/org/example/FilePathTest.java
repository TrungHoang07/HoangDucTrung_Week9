package org.example;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.File;

public class FilePathTest {
  @Test
  public void testFilePathRefactored() {
    // CÁCH 1: Dùng Paths.get (Khuyên dùng)
    // Java sẽ tự động thêm dấu phân tách đúng theo hệ điều hành đang chạy
    Path path = Paths.get("target", "test-data", "bank_logs.txt");

    // CÁCH 2: Dùng File.separator
    String pathLegacy = "target" + File.separator + "test-data" + File.separator + "bank_logs.txt";

    System.out.println("Đường dẫn an toàn trên mọi OS: " + path.toString());

    File file = path.toFile();
    assertNotNull(file, "File object phải được khởi tạo thành công");
  }
}