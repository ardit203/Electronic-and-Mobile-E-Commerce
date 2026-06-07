import type {Book, BookFormData} from "../../../../api/types/book.ts";
import useAuth from "../../../../hooks/useAuth.ts";
import {useNavigate} from "react-router";
import {useState} from "react";
import {Box, Button, Card, CardActions, CardContent, Typography} from "@mui/material";
import InfoIcon from "@mui/icons-material/Info";
import EditIcon from "@mui/icons-material/Edit";
import DeleteIcon from "@mui/icons-material/Delete";
import EditBookDialog from "../EditBookDialog/EditBookDialog.tsx";
import DeleteBookDialog from "../DeleteBookDialog/DeleteBookDialog.tsx";

interface BookCardProps {
    book: Book;
    onEdit: (id: number, data: BookFormData) => Promise<void>;
    onDelete: (id: number) => Promise<void>;
}

const BookCard = ({book, onEdit, onDelete}: BookCardProps) => {
    const {user} = useAuth();
    const isAdmin = user?.roles.includes('ROLE_ADMINISTRATOR') ?? false;

    const navigate = useNavigate();

    const [editBookDialogOpen, setEditBookDialogOpen] = useState<boolean>(false);
    const [deleteBookDialogOpen, setDeleteBookDialogOpen] = useState<boolean>(false);

    const handleEdit = async (id: number, data: BookFormData) => {
        try {
            console.log(data)
            await onEdit(id, data);
        } catch (err) {
            console.log(err)
        }
    };

    const handleDelete = async (id: number) => {
        try {
            await onDelete(id);
        } catch (err) {
            console.log(err)
        }
    };

    return (
        <>
            <Card sx={{maxWidth: 300, height: '100%', display: 'flex', flexDirection: 'column'}}>
                <CardContent sx={{flexGrow: 1, display: 'flex', flexDirection: 'column'}}>
                    <Typography variant='h5'>{book.name}</Typography>
                    <Typography variant='subtitle1' sx={{flexGrow: 1}}>{book.category}</Typography>
                    <Typography variant='h6' sx={{textAlign: 'right'}}>${book.state}</Typography>
                    <Typography variant='body2' sx={{textAlign: 'left'}}>{book.availableCopies} piece(s)
                        available</Typography>
                </CardContent>
                <CardActions sx={{justifyContent: 'space-between'}}>
                    <Button
                        startIcon={<InfoIcon/>}
                        onClick={() => navigate(`/books/${book.id}`)}
                    >
                        Info
                    </Button>
                    <Box>
                        {isAdmin && (
                            <Button
                                startIcon={<EditIcon/>}
                                color='warning'
                                onClick={() => setEditBookDialogOpen(true)}
                            >
                                Edit
                            </Button>
                        )}
                        {isAdmin && (
                            <Button
                                startIcon={<DeleteIcon/>}
                                color='error'
                                onClick={() => setDeleteBookDialogOpen(true)}
                            >
                                Delete
                            </Button>
                        )}
                    </Box>
                </CardActions>
            </Card>


            <EditBookDialog
                book={book}
                open={editBookDialogOpen}
                onClose={() => setEditBookDialogOpen(false)}
                onEdit={handleEdit}
            />
            <DeleteBookDialog
                book={book}
                open={deleteBookDialogOpen}
                onClose={() => setDeleteBookDialogOpen(false)}
                onDelete={handleDelete}
            />
        </>
    );
};

export default BookCard;