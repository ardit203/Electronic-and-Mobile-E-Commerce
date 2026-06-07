## Laboratory exercise 4 (2026) - group A

In the fourth laboratory exercise, the UI application from the previous laboratory exercise should be upgraded.

1. The UI application should support all CRUD operations for the entities book, author and country, which should be performed using the defined API. For connecting to the API, use the Axios library or whatever was given in the repository pattern.
2. When navigating to the route `/books`, a page should be displayed where all books will be listed and functionality for adding a new book should be enabled. You are free to define the components for the page view yourself, but make sure that they are modular and reusable. Regarding adding a new book, also implement it using a dialog (modal) component. Likewise, for each book, allow the user to update the book (edit) as well as delete a specific book (delete). Enable the same functionalities for authors and countries as well.
3. Encapsulate the logic for working with data in custom hooks (for example, useBooks, useAuthors, useCountries, etc.) and use them within the components to perform the specific CRUD operations. Keep in mind that after each CRUD operation, the data should be fetched again (refetch) to refresh the view.
4. Enable registration and login of users through JWT authentication and authorization on the routes "/Register" and "/login", respectively. For the purposes of this requirement, define the appropriate components and pages.
5. For an unauthenticated user, only the home page should be accessible. For all other pages, the user must be authenticated. Also, READ operations should be accessible to users with the roles USER and ADMINISTRATOR, and CREATE, UPDATE and DELETE should be accessible only to users with the role ADMINISTRATOR. For the purposes of this requirement, implement and use a ProtectedRoute component as well as appropriate checks for the user’s role.

---
<h2 id="yui_3_18_1_1_1778457036516_12">Лабораториска вежба 4 (2026) - група А</h2>

<div role="main"><div class="box py-3 generalbox center clearfix"><div class="no-overflow"><p dir="ltr"><span id="page3R_mcid2"><span dir="ltr" role="presentation">Во четвртата лабораториска вежба треба да се надгради UI апликација од претходната лабораториска вежба.</span></span></p>
<ol>
<li>UI апликацијата треба да ги поддржува сите CRUD операции за ентитетите: книга, автор и земја, кои треба да ги извршувате со помош на дефинираното API. За поврзување до API-то користете ја библиотеката Axios и, исто така, следете го repository pattern-от.</li>
<li>При навигирање до рутата "/books" треба да се прикаже страница на која ќе се излистаат сите книги и треба да биде овозможена функционалноста за додавање на нова книга. Имате слобода сами да ги дефинирате компонентите за изгледот на страницата, но внимавајте истите да бидат модуларни и реискористливи. Во однос на додавањето на нова книга, истото имплементирајте го со помош на dialog (modal) компонента. Исто така, за секоја книга овозможете корисникот да може да ја ажурира книгата (edit) како и да избрише одредена книга (delete). Истите функционалности овозможете ги и за авторите и земјите.</li>
<li>Логиката за работа со податоците енкапсулирајте ја во custom hooks (на пример, useBooks, useAuthors, useCountries и сл.) и искористете ги нив во рамки на компонентите за да извршите конкретна CRUD операција. Внимавајте дека при секоја CRUD операција треба наново да се повлечат податоците (refetch) и да се освежи приказот.</li>
<li>Овозможете регистрација и најава на корисници преку JWT автентикација и авторизација на рутите "/register" и "/login", соодветно. За потребите на ова барање, дефинирајте соодветни компоненти и страници.</li>
<li>За ненајавен корисник треба да е достапна само почетната страница. За сите останати страници корисникот мора да е автентициран. Исто така, READ операциите треба да се достапни за корисниците со улога USER и ADMINISTRATOR, а CREATE, UPDATE и DELETE треба да се достапни само за корисниците со улога ADMINISTRATOR. За потребите на ова барање имплементирајте и искористете ProtectedRoute компонента како и соодветни проверки за улогата на корисникот.</li>
</ol>
<p></p>
<p></p></div></div></div>