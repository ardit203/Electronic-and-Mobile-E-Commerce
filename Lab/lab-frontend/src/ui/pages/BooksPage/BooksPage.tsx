import './BooksPage.css';
import {Box, Button, CircularProgress} from '@mui/material';
import useBooks from "../../../hooks/useBooks.ts";
import BookGrid from "../../components/book/BookGrid/BookGrid.tsx";
import useAuth from "../../../hooks/useAuth.ts";
import {useState} from "react";
import AddBookDialog from "../../components/book/AddBookDialog/AddBookDialog.tsx";
import type {BookFormData} from "../../../api/types/book.ts";

const BooksPage = () => {
    const {books, loading, onAdd, onEdit, onDelete} = useBooks();
    const {user} = useAuth();
    const isAdmin = user?.roles.includes('ROLE_ADMINISTRATOR') ?? false;
    const [addBookDialogOpen, setAddBookDialogOpen] = useState<boolean>(false);


    const handleAdd = async (data: BookFormData) => {
        try {
            await onAdd(data);
        } catch (err) {
            console.log(err)
        }
    };

    return (
        <Box className='books-box'>
            {loading && (
                <Box className='progress-box'>
                    <CircularProgress/>
                </Box>
            )}
            {!loading &&
                <>
                    {isAdmin && (
                        <Box sx={{display: 'flex', justifyContent: 'flex-end', mb: 2}}>
                            <Button variant='contained' color='primary' onClick={() => setAddBookDialogOpen(true)}>
                                Add Book
                            </Button>
                        </Box>
                    )}
                    <BookGrid
                        books={books}
                        onEdit={onEdit}
                        onDelete={onDelete}
                    />
                    <AddBookDialog
                        open={addBookDialogOpen}
                        onClose={() => setAddBookDialogOpen(false)}
                        onAdd={handleAdd}
                    />
                </>
            }
        </Box>

    );
};

export default BooksPage;