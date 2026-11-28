# WordCourse (Ahmed Sayed - Math & Office Courses)

## الاستخدام بالعربي
1. افتح الملف `app/src/main/assets/course.json`.
2. لكل درس عدّل الحقل `url` وضع رابط الفيديو (mp4 أو m3u8 مباشر، أو رابط يوتيوب، أو صفحة تشغيل Bunny/Vimeo/Cloudflare). الحقل الفارغ يعرض رسالة "لم يُضف رابط".
3. الروابط الأربعة (المزيد من الكورسات، تحميل الملاحظات، الواجبات، الأسئلة الشائعة) داخل `links` في نفس الملف.
4. بديل بدون إعادة بناء: ارفع نسخة من `course.json` على استضافتك، ثم من تبويب الإعدادات في التطبيق ضع رابط الملف واضغط "حفظ وتحديث".
5. البناء: `gradle assembleDebug` (JDK 11 و Android SDK 33). الناتج: `app/build/outputs/apk/debug/app-debug.apk`.
6. التقدم والمفضلة محفوظان على الجهاز فقط (يبدأ التقدم من 0%). الضغط المطول على الدرس يضيفه للمفضلة.

## English
- Edit `app/src/main/assets/course.json` (lesson `url`, `links`, titles, banner texts). Optional remote JSON URL in Settings.
- Debug-signed APK only; sign your own release build with your own keystore (none included).
- Fonts bundled offline under `assets/fonts` (OFL licences included).

## Notes / not tested
- Built successfully with Gradle. NOT run on an emulator or a real phone: video playback, YouTube embed, RTL rendering and touch behaviour are untested on a device.
- `word_tile.png` and `laptop.png` are Microsoft Word artwork cropped from the design mock-up. Private use only; do not publish.
