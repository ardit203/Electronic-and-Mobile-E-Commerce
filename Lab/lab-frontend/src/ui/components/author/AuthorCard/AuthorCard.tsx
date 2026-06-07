import {Box, Button, Card, CardActions, CardContent, Typography} from '@mui/material';
import InfoIcon from '@mui/icons-material/Info';
import EditIcon from '@mui/icons-material/Edit';
import DeleteIcon from '@mui/icons-material/Delete';
import {useNavigate} from 'react-router';
import type {Author} from "../../../../api/types/author.ts";
import useAuth from "../../../../hooks/useAuth.ts";

interface AuthorCardProps {
    author: Author;
}

const AuthorCard = ({author}: AuthorCardProps) => {
    const {user} = useAuth();
    const isAdmin = user?.roles.includes('ROLE_ADMINISTRATOR') ?? false;
    const navigate = useNavigate();

    return (
        <Card sx={{maxWidth: 300}}>
            <CardContent>
                <Typography variant='h5'>{author.name}</Typography>
                <Typography variant='subtitle1'>{author.surname}</Typography>
                {/*<Typography variant='h6' sx={{textAlign: 'right'}}>${author.availableCopies}</Typography>*/}
                {/*<Typography variant='body2' sx={{textAlign: 'left'}}>{author.availableCopies} piece(s) available</Typography>*/}
            </CardContent>
            <CardActions sx={{justifyContent: 'space-between'}}>
                <Button
                    startIcon={<InfoIcon/>}
                    onClick={() => navigate(`/authors/${author.id}`)}
                >
                    Info
                </Button>
                <Box>
                    <Box>
                        {isAdmin && (
                            <Button
                                startIcon={<EditIcon/>}
                                color='warning'
                            >
                                Edit
                            </Button>
                        )}
                        {isAdmin && (
                            <Button
                                startIcon={<DeleteIcon/>}
                                color='error'
                            >
                                Delete
                            </Button>
                        )}
                    </Box>
                </Box>
            </CardActions>
        </Card>
    );
};

export default AuthorCard;