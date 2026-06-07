# Laboratory Exercise 1 (2026) - Group A

It is required to develop an API for renting books from a certain library with several functionalities such as:

* adding a new book that can be rented;
* updating an existing record for a specific book;
* deleting a book that is no longer in good condition and cannot be rented; and
* marking a book as rented.

For this laboratory exercise, you need to create an appropriate Spring Boot application, i.e. an API. Regarding the database, you are required to use PostgreSQL in combination with Flyway for managing migrations.

* Within the application, the following data is stored for books: id (Long), createdAt (LocalDateTime), updatedAt (LocalDateTime), name (String), category (enum), author (Author), state (enum), and availableCopies (Integer).
* The category of the book can be: NOVEL, THRILER, HISTORY, FANTASY, BIOGRAPHY, CLASSICS or DRAMA, and the state: GOOD or BAD.
* For each author, the following data is stored: id (Long), createdAt (LocalDateTime), updatedAt (LocalDateTime), name (String), surname (String), and country (Country).
* For each country, the following data is stored: id (Long), name (String), and continent (String).

Using a layered architecture, appropriate models, repositories, services, and controllers should be defined. For each of the entities, you need to insert initial data through a migration. For the DTOs, you need to define validation wherever you consider it appropriate. For handling the errors that may occur during execution, define an appropriate exception handler. Also, with the help of SwaggerUI, you need to demonstrate the successful execution of the API calls. Note: Wherever you consider it necessary, you may upgrade the application with elements that are not explicitly mentioned above, but are covered in the materials from the auditory exercises.

---
<h2>Лабораториска вежба 1 (2026) - група А</h2>

<div class="no-overflow" id="yui_3_18_1_1_1772938005846_14"><p>Потребно е да се изработи API за изнајмување на книги од одредена библиотека со неколку функционалности како:</p>
<ul id="yui_3_18_1_1_1772938005846_13">
<li>додавање нова книга којашто може да се изнајми;</li>
<li id="yui_3_18_1_1_1772938005846_12">ажурирање на постоечки запис за одредена книга;</li>
<li>бришење книга која веќе не е во добра состојба и не може да се изнајмува; и</li>
<li>обележување книга како изнајмена.</li>
</ul>
<p>За оваа лабораториска вежба потребно е да креирате соодветна Spring Boot апликација, односно API. Во однос на базата на податоци, потребно е да користите PostgreSQL во комбинација со Flyway за управување со миграциите.</p>
<ul>
<li>Во рамки на апликацијата се чуваат следните податоци за книгите: id (Long), createdAt (LocalDateTime), updatedAt (LocalDateTime), name (String), category (enum), author (Author), state (enum) и availableCopies (Integer).</li>
<li>Категоријата на книгата може да биде: NOVEL, THRILER, HISTORY, FANTASY, BIOGRAPHY, CLASSICS или DRAMA, а состојбата: GOOD или BAD.</li>
<li>За секој автор пак се чуваат податоците: id (Long), createdAt (LocalDateTime), updatedAt (LocalDateTime), name (String), surname (String) и country (Country).</li>
<li>За секоја земја се чуваат податоците: id (Long), name (String) и continent (String).</li>
</ul>
<p>Користејќи слоевита архитектура треба да се дефинираат соодветни модели, репозиториуми, сервиси и контролери.&nbsp;За секој од ентитетите потребно е да внесете иницијални податоци преку миграција. За DTOs потребно е да дефинирате валидација таму каде што сметате дека е соодветно. За справување со грешките што можат да настанат при извршување дефинирајте соодветен exception handler.&nbsp;Исто така, со помош на SwaggerUI потребно е да прикажете успешно извршување на API повиците. Забелешка: Секаде каде што е проценувате дека е потребно може да ја надградите апликацијата со елементи што не се експлицитно спомнати погоре, а се покриени во материјалите од аудиториски вежби.</p></div>