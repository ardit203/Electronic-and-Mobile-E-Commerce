## Laboratory exercise 3 (2026) - group A

In the third laboratory exercise, it is necessary to upgrade the existing API application with authentication and authorization with an implementation based on JSON Web Token (JWT). If in any of the endpoint implementations you send the user as a parameter (query parameter, path variable, etc.), change it so that the user will be identified only according to the token sent in the header of the request.

Also, in this laboratory exercise, a UI application should be built for the book rental API from the previous three laboratory exercises using the TypeScript library React.

1. Within the UI application, 4 routes should be implemented: "/", "/books", "/authors", "/countries". The route "/" should lead to the home page of the application. The route "/books" should lead to a page where all books will be listed, the route "/authors" to a page with all authors, and the route "/countries" to a page with all countries. For implementing the routing, use the react-router library.
2. The UI application should support all READ operations for the entities: book, author and country, which should be executed using the defined API (that is, for each entity there should be a route "/{entities}" and "/{entities}/:id"). For connecting to the API, use the Axios library and, also, follow the repository pattern.
3. You have the freedom to define the components for the appearance of the page yourself, but make sure they are modular and reusable.
4. Encapsulate the logic for working with data in custom hooks, for example, useBooks, useAuthors, useCountries, etc., and use them within the components to execute the specific READ operation.
5. Define shared components that you will reuse for all pages, for example Header, Footer, etc. For this purpose, define the Layout component and use the functionalities offered by the react-router library. Also, for defining the appearance, use the components offered by Material UI.

---

<h2>Лабораториска вежба 3 (2026) - група А</h2>

<div role="main" id="yui_3_18_1_1_1777231759893_14"><div class="box py-3 generalbox center clearfix" id="yui_3_18_1_1_1777231759893_13"><div class="no-overflow" id="yui_3_18_1_1_1777231759893_12"><p>Во третата лабораториска вежба потребно е да надгради постоечката API апликација со автентикација и авторизација со имплементација базирана на JSON Web Token (JWT). Ако во некоја од имплементациите на endpoints корисникот го праќате како параметар (query parameter, path variable, etc.), променете го тоа така што корисникот ќе го идентификувате единствено според токенот испратен во заглавјето на request-от.</p>
<p>Исто така, во оваа лабораториска вежба треба да се изгради UI апликација за API-то за изнајмување на книги од претходните три лабораториски вежби користејќи ја TypeScript библиотеката React.</p>
<ol>
<li>Во рамки на UI апликацијата треба да се имплементираат 4 рути: "/", "/books", "/authors", "/countries". Рутата "/" треба да води кон почетната (home) страница на апликацијата. Рутата "/books" треба да води кон страница каде што ќе бидат излистани сите книги, рутата "/authors" кон страница со сите автори, а рутата "/countries" кон страница со сите земји. За имплементирање на рутирањето користете ја библиотеката react-router.</li>
<li>UI апликацијата треба да ги поддржува сите READ операции за ентитетите: книга, автор и земја, кои треба да ги извршувате со помош на дефинираното API (односно, за секој ентитет треба да има рута "/{entities}" и "/{entities}/:id"). За поврзување до API-то користете ја библиотеката Axios и, исто така, следете го repository pattern-от.</li>
<li>Имате слобода сами да ги дефинирате компонентите за изгледот на страницата, но внимавајте истите да бидат модуларни и реискористливи.</li>
<li>Логиката за работа со податоците енкапсулирајте ја во custom hooks (на пример, useBooks, useAuthors, useCountries и сл.) и искористете ги нив во рамки на компонентите за да извршите конкретна READ операција.</li>
<li>Дефинирајте споделени компоненти коишто ќе ги реискористите за сите страници, на пример Header, Footer итн. За оваа цел дефинирајте компонентата Layout и искористете ги функционалностите што ги нуди библиотеката react-router. Исто така, за дефинирање на изгледот користете ги компонентите што ги нуди Material UI.</li>
</ol></div></div><div class="modified">Last modified: Sunday, 26 April 2026, 8:16 AM</div></div>