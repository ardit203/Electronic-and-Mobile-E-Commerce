## Laboratory Exercise 2 (2026) - Group A Completion requirements

In the second laboratory exercise, the book rental application developed in the first laboratory exercise should be upgraded.

It is required to add the following functionalities:

**1. Listing and searching books with pagination**

An endpoint should be enabled for listing books with support for:

- pagination (page, size)
- sorting by book name and by creation date
- filtering by category
- filtering by condition/state
- filtering by author
- filtering based on whether the book has available copies

When returning the results, the entire entity should not be returned directly, but an appropriate DTO or projection should be used for display.

**2. Using projections**

Projection interfaces should be defined for displaying book data.

At minimum, the following are required:

- a projection for a short book view, which will contain:
  - id
  - name
  - category
  - state
  - availableCopies

- a projection for an extended book view, which will contain:
  - id
  - name
  - category
  - state
  - availableCopies
  - author’s first and last name
  - author’s country

At least one endpoint should be enabled that returns data through a projection instead of through an entity or a classic DTO.

**3. Using EntityGraph**

Relations between Book, Author, and Country already exist in the application. It is required to use EntityGraph for optimized loading of related entities.

At least one book-reading operation should be implemented in which:

- together with the book, the author will also be loaded
- together with the author, the country will also be loaded

The goal is to avoid unnecessary additional SQL queries when reading the data.

**4. Database View**

A database view should be created through a Flyway migration that will allow a simpler display of book information.

The view should contain data such as:

- book id
- book name
- category
- state
- number of available copies
- author’s full name
- country name

On top of the view, it is required to:

- define an appropriate read-only model or projection
- enable an endpoint for viewing the data from the view

**5. Materialized View**

A materialized view should be created through a Flyway migration that will contain aggregated library data.

The materialized view should display statistics by category, for example:

- category
- total number of books in that category
- total number of available copies
- number of books that are not in good condition

On top of the materialized view, it is required to:

- enable an appropriate endpoint for viewing it
- read the data through an appropriate model, projection, or DTO

**6. Scheduled Event for refreshing the materialized view**

Since the materialized view is not updated automatically, it is required to implement a scheduled task that will refresh it periodically.

It is required to:

- use `@Scheduled`
- refresh the materialized view at a defined time interval
- log when the refresh starts and when it ends

The interval can be defined at your discretion or through a configuration property.

**7. Event Handling when renting a book**

The system already has functionality for marking a book as rented, that is, decreasing the number of available copies. This logic should now be extended with event handling.

It is required to:

- publish an appropriate event when a book is successfully rented
- define a listener that will process this event

When processing the event, it is required to implement at least one of the following:

- log a message that the book has been rented
- save a record in a separate activity table
- check whether the number of available copies has dropped to 0 and save a special message or event

**8. Listener for unavailable books**

A listener or appropriate event handler should be implemented that will react when a certain book becomes unavailable, that is, when `availableCopies = 0`.

In this situation, the system should:

- record that the book is currently unavailable
- make this information visible through a log or through a separate table in the database

**9. Activity logging**

A simple activity log should be introduced into the system. For every successful book rental, a record should be saved with:

- id
- book name
- event time
- event type

These records may be populated through a listener connected to the book rental event.

It is required to enable an endpoint for viewing these records, preferably with pagination.

**10. Documentation and API display**

With the help of SwaggerUI, the newly added endpoints should be displayed and tested.

In particular, the following should be demonstrated:

- listing books with pagination
- an endpoint that uses a projection
- an endpoint that reads from a view
- an endpoint that reads from a materialized view
- successful processing of a book rental and the corresponding event/listener effect

**Note**

Wherever you assess that it is necessary, you may further upgrade the application with additional elements that are not explicitly listed above, as long as they are in accordance with the material from the tutorial/auditory exercises.


---
<h2>Лабораториска вежба 2 (2026) - група А</h2>
<div role="main"><div class="box py-3 generalbox center clearfix"><div class="no-overflow"><p>Во втората лабораториска вежба треба да се&nbsp;<strong>надгради апликацијата за изнајмување на книги</strong> изработена во првата лабораториска вежба.&nbsp;</p>
<p></p>
<p>Потребно е да се додадат следните функционалности:</p>
<p><strong>1. Листање и пребарување на книги со pagination</strong></p>
<p>Да се овозможи endpoint за листање на книги со поддршка за:</p>
<ul>
<li>pagination (page, size)</li>
<li>сортирање по име на книга и по датум на креирање</li>
<li>филтрирање по категорија</li>
<li>филтрирање по состојба</li>
<li>филтрирање по автор</li>
<li>филтрирање според тоа дали книгата има достапни примероци</li>
</ul>
<p>При враќањето на резултатите да не се враќа целиот ентитет директно, туку да се користи соодветен DTO или projection за приказ.</p>
<p></p>
<p><strong>2. Користење на projections</strong></p>
<p>Да се дефинираат <strong>projection интерфејси</strong> за приказ на податоци за книгите.</p>
<p>Минимум потребно е:</p>
<ul>
<li>projection за краток приказ на книга, кој ќе содржи:</li>
<ul>
<li>id</li>
<li>name</li>
<li>category</li>
<li>state</li>
<li>availableCopies</li>
</ul>
<li>projection за проширен приказ на книга, кој ќе содржи:</li>
<ul>
<li>id</li>
<li>name</li>
<li>category</li>
<li>state</li>
<li>availableCopies</li>
<li>име и презиме на авторот</li>
<li>држава на авторот</li>
</ul>
</ul>
<p>Да се овозможи барем еден endpoint што ќе враќа податоци преку projection наместо преку ентитет или класичен DTO.</p>
<p></p>
<p><strong>3. Користење на EntityGraph</strong></p>
<p>Во апликацијата веќе постојат релации помеѓу Book, Author и Country. Потребно е да се искористи <strong>EntityGraph</strong> за оптимизирано вчитување на поврзаните ентитети.</p>
<p>Да се имплементира барем една операција за читање на книги при која:</p>
<ul>
<li>заедно со книгата ќе се вчита и авторот</li>
<li>заедно со авторот ќе се вчита и државата</li>
</ul>
<p>Целта е да се избегнат непотребни дополнителни SQL повици при читање на податоците.</p>
<p></p>
<p><strong>4. Database View</strong></p>
<p>Да се креира <strong>database view</strong> преку Flyway миграција која ќе овозможи поедноставен приказ на информации за книгите.</p>
<p>View-от треба да содржи податоци како:</p>
<ul>
<li>id на книга</li>
<li>име на книга</li>
<li>категорија</li>
<li>состојба</li>
<li>број на достапни примероци</li>
<li>полно име на авторот</li>
<li>име на државата</li>
</ul>
<p>Над view-от потребно е:</p>
<ul>
<li>да се дефинира соодветен read-only модел или projection</li>
<li>да се овозможи endpoint за преглед на податоците од view-от</li>
</ul>
<p></p>
<p><strong>5. Materialized View</strong></p>
<p>Да се креира <strong>materialized view</strong> преку Flyway миграција која ќе содржи агрегирани податоци за библиотеката.</p>
<p>Materialized view-от треба да прикажува статистика по категорија, на пример:</p>
<ul>
<li>категорија</li>
<li>вкупен број книги во таа категорија</li>
<li>вкупен број достапни примероци</li>
<li>број на книги што не се во добра состојба</li>
</ul>
<p>Над materialized view-от потребно е:</p>
<ul>
<li>да се овозможи соодветен endpoint за преглед</li>
<li>податоците да се читаат преку соодветен модел, projection или DTO</li>
</ul>
<p></p>
<p><strong>6. Scheduled Event за освежување на materialized view</strong></p>
<p>Бидејќи materialized view не се ажурира автоматски, потребно е да се имплементира <strong>scheduled задача</strong> која периодично ќе го освежува.</p>
<p>Потребно е:</p>
<ul>
<li>да се користи @Scheduled</li>
<li>materialized view да се освежува на определен временски интервал</li>
<li>логирајте кога започнува и кога завршува освежувањето</li>
</ul>
<p>Интервалот може да биде дефиниран според ваша проценка или преку configuration property.</p>
<p></p>
<p><strong>7. Event Handling при изнајмување книга</strong></p>
<p>Во системот веќе постои функционалност за обележување книга како изнајмена, односно намалување на бројот на достапни примероци. Оваа логика сега треба да се прошири со <strong>event handling</strong>.</p>
<p>Потребно е:</p>
<ul>
<li>при успешно изнајмување на книга да се објави соодветен event</li>
<li>да се дефинира listener кој ќе го обработи овој event</li>
</ul>
<p>При обработката на event-от, потребно е да се реализира барем едно од следните:</p>
<ul>
<li>да се запише лог порака дека книгата е изнајмена</li>
<li>да се запише евиденција во посебна табела за активности</li>
<li>да се провери дали бројот на достапни примероци е намален на 0 и да се запише посебна порака или настан</li>
</ul>
<p></p>
<p><strong>8. Listener за недостапни книги</strong></p>
<p>Да се имплементира listener или соодветен event handler кој ќе реагира кога одредена книга станува недостапна, односно кога availableCopies = 0.</p>
<p>При оваа состојба, системот треба:</p>
<ul>
<li>да евидентира дека книгата моментално не е достапна</li>
<li>да овозможи оваа информација да биде видлива преку лог или преку посебна табела во база</li>
</ul>
<p></p>
<p><strong>9. Евиденција на активности</strong></p>
<p>Да се воведе едноставна евиденција на активности во системот. За секое успешно изнајмување на книга, потребно е да се зачува запис со:</p>
<ul>
<li>id</li>
<li>име на книгата</li>
<li>време на настанот</li>
<li>тип на настан</li>
</ul>
<p>Овие записи може да се полнат преку listener поврзан со event-от за изнајмување книга.</p>
<p>Потребно е да се овозможи endpoint за преглед на овие записи, по можност со pagination.</p>
<p></p>
<p><strong>10. Документација и API приказ</strong></p>
<p>Со помош на SwaggerUI потребно е да се прикажат и тестираат новододадените endpoints.</p>
<p>Посебно треба да се демонстрира:</p>
<ul>
<li>листање книги со pagination</li>
<li>endpoint што користи projection</li>
<li>endpoint што чита од view</li>
<li>endpoint што чита од materialized view</li>
<li>успешна обработка на изнајмување книга и соодветен event/listener ефект</li>
</ul>
<p></p>
<p></p>
<p><strong>Забелешка</strong></p>
<p>Секаде каде што проценувате дека е потребно, можете да ја надградите апликацијата и со дополнителни елементи што не се експлицитно наведени погоре, а се во согласност со материјалот од аудиториските вежби.</p></div></div></div>
