// Publish project specific data
(function() {
rh = window.rh;
model = rh.model;
var defaultTopic = "First_Topic.htm";
rh._.exports(defaultTopic);
rh.consts('DEFAULT_TOPIC', encodeURI("First_Topic.htm"));
rh.consts('HOME_FILEPATH', encodeURI('index.htm'));
rh.consts('START_FILEPATH', encodeURI('index.htm'));
rh.consts('HELP_ID', 'e60013f3-41a3-4fdd-b6b3-219d50e95e01' || 'preview');
rh.consts('LNG_SUBSTR_SEARCH', 0);

model.publish(rh.consts('KEY_LNG_NAME'), "ru");
model.publish(rh.consts('KEY_DIR'), "ltr");
model.publish(rh.consts('KEY_LNG'), {"BreadcrumbStart":"Головна:","BrsNextButton":"Далі","BrsPrevButton":"Назад","CloseFavorites":"Закрити Вибране","ContentsTab":"Зміст","CookiesAcceptText":"Ми просимо вас приймати всі файли cookies з метою підвищення продуктивності, зручності читання та роботи з інтерфейсом користувача. Файли cookie використовуються для створення закладок у розділах Вибраного та відновлення змісту, індексу та глосарію під час зміни розділу. Цей параметр задається лише один раз, а відновити його попереднє значення можна, очистивши файли cookie браузера.","CookiesAcceptButton":"Прийняти","CookiesDenyButton":"Пізніше","EditFavorites":"Редагувати Вибране","FavoriteArticle":"збережена стаття","FavoriteArticles":"збережені статті","Expand All":"Розгорнути все","Filter":"Фільтр","Select Bookmark":"Вибрати закладку","Download PDF":"Завантажити PDF","Search":"Пошук","Share":"Поділитися","Collapse All":"Згорнути все","Remove Highlight":"Зняти виділення","Print":"Друк","Favorites":"Вибране","FullScreenButton":"Повноекранний режим","GlossaryTab":"Глоссарий","GlossResultHeaderLabel":"Словник глосарію","HideLeftPanelTip":"Сховати ліву панель","HideResults":"Приховати результати","HomeButton":"Головна","HomePageLogoTitle":"Логотип","HomePageSubtitle":"Як ми можемо допомогти вам?","IndexTab":"Індекс","MCSearchResultShowFullTopic":"Додаткові відомості…","MiniTOCCaption":"У цьому розділі","NoResultsFoundText":"Результати не знайдено","PrintButtonTip":"Друк","RemoveFavItem":"Видалити","RemoveHighlight":"Зняти виділення","ResultsFoundText":"Знайдено результати для %2: %1","SearchPlaceHolder":"Пошук…","IndexFilterKewords":"Фільтрувати ключові слова","GlossaryFilterTerms":"Фільтрувати терміни","SetAsFavorite":"Призначити обраним","ShowLeftPanelTip":"Показати ліву панель","TOCTileArticlesCount":"статті","ToTopButtonTip":"Вгору","UnsetAsFavorite":"Видалити з Вибраного","TopicHiddenText":"Цей розділ відфільтровано відповідно до вибраних фільтрів.","ResetFilters":"Скинути фільтри","SkipToMainContent":"Перейти до основного контенту","ClearSearchBox":"Очистити поле пошуку","RemoveFilter":"Видалити фільтр","SelectedFilters":"Вибрані фільтри","CloseSidebar":"Закрити бічну панель","OpenMenu":"Відкрити меню","CloseMenu":"Закрити меню","ViewMore":"Показати більше","SearchPaginationLabel":"З %1 до %2 з %3 результатів","NextSearchResults":"Наступна сторінка пошуку","PrevSearchResults":"Попередня сторінка пошуку"});

model.publish(rh.consts('KEY_HEADER_TITLE'), "eHospital");
model.publish(rh.consts('PDF_FILE_NAME'), "");
model.publish(rh.consts('MAX_SEARCH_RESULTS'), "20");
model.publish(rh.consts('KEY_SKIN_FOLDER_NAME'), "Orange");
model.publish(rh.consts('CHAT_API_SESSION_TOKEN'), "");
model.publish(rh.consts('CHAT_API_PROJ_ID'), "");

model.publish(rh.consts('KEY_SUBSTR_SEARCH'), "");
model.publish(rh.consts('KEY_LOGO_URL'), "");
model.publish(rh.consts('KEY_SPECIAL_CHARS'), "0;1;2;3;4;5;6;7;8;9");
})();
