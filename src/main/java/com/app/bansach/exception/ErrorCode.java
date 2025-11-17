package com.app.bansach.exception;

import lombok.Getter;

@Getter
public Enum ErroCode {
    UNCATEGORIZED_EXCEPTION(9999, "Lỗi không xác định"),
    INVALID_KEY(1001, "Lỗi không xác định"),

    // Auth errors
    INVALID_CREDENTIALS(2001, "Tài khoản hoặc mật khẩu không đúng"),
    TAI_KHOAN_EXISTED(2002, "Tài khoản đã tồn tại"),
    EMAIL_EXISTED(2003, "Email đã tồn tại"),
    TOKEN_MISSING(2004, "Token không tồn tại"),
    TOKEN_INVALID(2005, "Token không hợp lệ"),
    TOKEN_EXPIRED(2006, "Token đã hết hạn"),
    ACCESS_DENIED(2007, "Không có quyền truy cập"),
    ADMIN_ONLY(2008, "Chỉ dành cho quản trị viên"),
    CUSTOMER_ONLY(2009, "Chỉ dành cho khách hàng"),

    // TheLoai errors
    THE_LOAI_NOT_FOUND(3001, "Không tìm thấy thể loại"),
    THE_LOAI_EXISTED(3002, "Thể loại đã tồn tại"),

    // SanPham errors
    SAN_PHAM_NOT_FOUND(4001, "Không tìm thấy sản phẩm"),
    INSUFFICIENT_STOCK(4002, "Không đủ số lượng trong kho"),

    // User errors
    USER_NOT_FOUND(5001, "Không tìm thấy người dùng"),

    // DonHang errors
    DON_HANG_NOT_FOUND(6001, "Không tìm thấy đơn hàng"),
    INVALID_ORDER_STATUS(6002, "Trạng thái đơn hàng không hợp lệ"),
    EMPTY_CART(6003, "Giỏ hàng trống"),

    // File errors
    FILE_UPLOAD_ERROR(7001, "Lỗi khi upload file"),
    FILE_EMPTY(7002, "File rỗng");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
