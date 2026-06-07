import './App.css';
import {BrowserRouter, Route, Routes} from 'react-router';
import Layout from './ui/components/layout/Layout/Layout.tsx';
import HomePage from './ui/pages/HomePage/HomePage.tsx';
import BooksPage from "./ui/pages/BooksPage/BooksPage.tsx";
import BookDetailsPage from "./ui/pages/BookDetailsPage/BookDetailsPage.tsx";
import AuthorsPage from "./ui/pages/AuthorsPage/AuthorsPage.tsx";
import AuthorDetailsPage from "./ui/pages/AuthorDetailsPage/AuthorDetailsPage.tsx";
import CountriesPage from "./ui/pages/CountriesPage/CountriesPage.tsx";
import CountryDetailsPage from "./ui/pages/CountryDetailsPage/CountryDetailsPage.tsx";
import ProtectedRoute from "./ui/components/routing/ProtectedRoute/ProtectedRoute.tsx";
import RegisterPage from "./ui/pages/RegisterPage/RegisterPage.tsx";
import LoginPage from "./ui/pages/LoginPage/LoginPage.tsx";
import AuthLogsPage from "./ui/pages/AuthLogsPage/AuthLogsPage.tsx";

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path='/register' element={<RegisterPage/>}/>
                <Route path='/login' element={<LoginPage/>}/>
                <Route path='/' element={<Layout/>}>
                    <Route index element={<HomePage/>}/>
                    <Route element={<ProtectedRoute/>}>
                        <Route path='books' element={<BooksPage/>}/>
                        <Route path='books/:id' element={<BookDetailsPage/>}/>
                        <Route path='authors' element={<AuthorsPage/>}/>
                        <Route path='authors/:id' element={<AuthorDetailsPage/>}/>
                        <Route path='countries' element={<CountriesPage/>}/>
                        <Route path='countries/:id' element={<CountryDetailsPage/>}/>
                        <Route path='logs' element={<AuthLogsPage/>}/>
                    </Route>
                </Route>
            </Routes>
        </BrowserRouter>
    );
}

export default App;
