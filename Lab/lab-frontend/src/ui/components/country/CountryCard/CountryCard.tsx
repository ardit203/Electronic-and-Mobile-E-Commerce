import {Box, Button, Card, CardActions, CardContent, Typography} from '@mui/material';
import InfoIcon from '@mui/icons-material/Info';
import EditIcon from '@mui/icons-material/Edit';
import DeleteIcon from '@mui/icons-material/Delete';
import {useNavigate} from 'react-router';
import type {Country} from "../../../../api/types/country.ts";
import useAuth from "../../../../hooks/useAuth.ts";

interface CountryCardProps {
    country: Country;
}

const CountryCard = ({country}: CountryCardProps) => {
    const navigate = useNavigate();
    const {user} = useAuth();
    const isAdmin = user?.roles.includes('ROLE_ADMINISTRATOR') ?? false;

    return (
        <Card sx={{maxWidth: 300}}>
            <CardContent>
                <Typography variant='h5'>{country.name}</Typography>
                <Typography variant='subtitle1'>{country.continent}</Typography>
                {/*<Typography variant='h6' sx={{textAlign: 'right'}}>${country.availableCopies}</Typography>*/}
                {/*<Typography variant='body2' sx={{textAlign: 'left'}}>{country.availableCopies} piece(s) available</Typography>*/}
            </CardContent>
            <CardActions sx={{justifyContent: 'space-between'}}>
                <Button
                    startIcon={<InfoIcon/>}
                    onClick={() => navigate(`/countries/${country.id}`)}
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

export default CountryCard;