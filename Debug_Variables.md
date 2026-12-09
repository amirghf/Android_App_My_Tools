# 🛠️ متغیرهای دیباگ (Debug Variables) - My_Tools

این فایل فهرست برچسب‌های لاگ‌کت (Logcat Debug Tags) برنامه My_Tools است. همه لاگ‌ها فقط در نسخه دیباگ (`BuildConfig.DEBUG == true`) فعال هستند و هر برچسب دارای شماره یکتا و دائمی است.

---

| زیربند | برچسب (Tag) | سطح Logcat | رنگ Logcat | محل در کد | توضیح فارسی |
| :--- | :--- | :--- | :--- | :--- | :--- |
| ۱.۱۳ (و ۱.۵) | `DBG_01_app_start` | Info | سبز | `MainActivity.kt` | زمان شروع برنامه از onCreate تا اولین فریم بر حسب میلی‌ثانیه |
| ۱.۵ | `DBG_02_nav_route` | Debug | آبی | `AppNavHost.kt` | مسیر مقصد در هر ناوبری و تغییر صفحه |
| ۱.۱۰ | `DBG_03_datastore_io` | Verbose | خاکستری | `AppPreferences.kt` | عملیات خواندن و نوشتن DataStore و نام کلید مربوطه |
| ۱.۷ | `DBG_04_registry_info` | Info | سبز | `ToolRegistry.kt` | تعداد کل ابزارها به تفکیک بخش در زمان شروع |
| ۱.۸ | `DBG_05_search_query` | Debug | آبی | `SearchViewModel.kt` | عبارت جستجو و تعداد نتایج پیدا شده |
| ۱.۱۴ | `DBG_06_input_error` | Warn | نارنجی | `NumberParser.kt` | ورودی عددی نامعتبر یا خالی گرفته‌شده در ابزارها |
| ۱.۱۴ | `DBG_07_exception` | Error | قرمز | `ToolResult.kt` | استثنای غیرمنتظره و خطای محاسباتی گرفته‌شده |
| ۱.۱۲ | `DBG_08_component_demo` | Debug | آبی | `ComponentsDemoScreen.kt` | رویدادهای لمس، کپی و انتخاب در صفحه دمو |
| ۱.۱۶ | `DBG_09_bottom_tabs` | Debug | آبی | `AppNavHost.kt` | کلیک روی تب پایین: بخش مقصد و مسیر فعلی |
| ۱.۱۵ | `DBG_10_system_bars` | Info | سبز | `MainActivity.kt` | یک بار هنگام شروع: isDark، فاصله بالای نوار وضعیت و فاصله پایین نوار ناوبری (px) |
| ۱.۱۷ | `DBG_11_locale_info` | Info | سبز | `MainActivity.kt` | زبان فعال و مقدار app_name هنگام شروع |
| ۱.۱۸ | `DBG_12_main_shell` | Info | سبز | `AppNavHost.kt` | مسیر شروع و تغییر تب (نام تب تازه) |
| ۱.۲۱ | `DBG_13_tab_switch` | Debug | آبی | `MainShell.kt` | نام تب و میلی‌ثانیه از کلیک تا ساخت محتوای تب (ضمناً DBG_09 و DBG_12 از این پس در MainShell.kt ثبت می‌شوند) |
| ۱.۲۲ | `DBG_14_favorites_tab` | Info | سبز | `FavoritesContent.kt` | وضعیت بارگذاری و تعداد علاقه‌مندی‌ها و اخیراً |
| ۱.۲۳ | `DBG_15_tool_icons` | Warn | نارنجی | `ToolIcons.kt` | نبودن آیکون برای یک شناسه ابزار (استفاده از آیکون جایگزین) |
