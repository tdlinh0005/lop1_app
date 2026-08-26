# Mầm Ơi — Android design system

Nguồn chuẩn cho giao diện native Jetpack Compose của Mầm Ơi. Các màn hình riêng có thể ghi đè bằng tài liệu trong `pages/`.

## Trải nghiệm học tập

- Đối tượng: học sinh lớp 1, có thể dùng độc lập sau khi người lớn mở đúng bài.
- Mỗi bài dài khoảng 8–12 phút và luôn đi theo ba chặng: **Khám phá → Luyện tập → Vận dụng**.
- Không kiểm tra trước khi dạy. Chặng Khám phá phải cho bé nghe, nhìn và làm quen nội dung trước.
- Mỗi màn hình chỉ có một hành động chính. Câu hướng dẫn ngắn, có thể nghe lại bằng giọng Việt.
- Phản hồi sai không trừng phạt; cho bé nghe lại và thử tiếp. Phản hồi đúng giải thích ngắn điều vừa học.
- Nhân vật Mầm dẫn dắt ở đầu bài, chặng khám phá và màn chúc mừng; không che nội dung học.

## Ngôn ngữ thị giác

- Phong cách: mềm, tròn, sáng và có chiều sâu nhẹ; tránh trang trí dày đặc.
- Màu nền `Paper #FFF9EF`; bề mặt chính màu trắng.
- Hành động Tiếng Việt dùng `Violet #6558D7`; Toán dùng `Coral #B5473C`; các môn khám phá dùng `Mint #197D68`.
- Thành công dùng `Mint`; cần thử lại dùng `Coral`; phần thưởng dùng `Sun #FFC95C`.
- Chữ chính `Ink #25304D`, chữ phụ `Muted #59627A`; không đặt chữ phụ lên nền không đủ tương phản.
- Bo góc 16–30dp; khoảng cách theo nhịp 4/8dp; bóng đổ nhẹ chỉ dùng cho thẻ cấp cao.
- Dùng icon vector `MamIcon` nhất quán cho điều hướng, âm thanh, trạng thái và phần thưởng. Emoji chỉ được dùng như dữ liệu minh hoạ của câu hỏi, không dùng làm nút hoặc icon hệ thống.

## Thành phần và khả năng tiếp cận

- Vùng chạm Android tối thiểu 48×48dp; khoảng cách giữa hai vùng chạm ít nhất 8dp.
- Nút chính cao 56–58dp, có nhãn động từ rõ ràng.
- Trạng thái đúng/sai luôn có icon, chữ và màu; không truyền đạt chỉ bằng màu.
- Thứ tự đọc của trình đọc màn hình phải trùng thứ tự hiển thị. Hình trang trí được loại khỏi accessibility tree.
- Tôn trọng status bar, navigation bar và vùng cuộn; nội dung không bị che ở điện thoại nhỏ hoặc landscape.
- Chữ thân bài tối thiểu 16sp; nội dung học trọng tâm 34sp trở lên khi phù hợp.
- Chuyển động chỉ hỗ trợ ý nghĩa phản hồi, không làm dịch chuyển bố cục và phải hoạt động được khi tắt animation hệ thống.

## Cấu trúc màn hình bài học

1. Màn chào: tên bài, môn/tập, ba chặng và một nút bắt đầu.
2. Khám phá: nội dung lớn, lời đọc mẫu, nút xác nhận đã nghe–quan sát; không có đáp án đánh đố.
3. Luyện tập: câu hỏi nghe/nhìn và ba thẻ đáp án lớn.
4. Vận dụng: câu hỏi hoặc hoạt động dùng điều vừa học trong tình huống mới.
5. Hoàn thành: ba hạt nắng, nhân vật Mầm, nội dung vừa hoàn thành và đường về trang Hôm nay.

## Kiểm tra trước khi giao

- Build, unit test và Android Lint đều thành công.
- Kiểm tra preview điện thoại nhỏ 360×800, chữ lớn 1.3x, landscape 720×480 và tablet 800×1100.
- Không còn emoji dùng như icon hệ thống; mọi nút icon có mô tả truy cập.
- Mọi bước đều phát đúng nội dung học, không chỉ đọc lệnh thao tác.
- Nội dung cuộn được và không bị thanh hệ thống che.
