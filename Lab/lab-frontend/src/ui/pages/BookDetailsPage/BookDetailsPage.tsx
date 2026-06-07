import {Link, useNavigate, useParams} from 'react-router';
import {
    Box, Breadcrumbs, Button, Chip, CircularProgress, Grid, Paper, Stack, Typography
} from '@mui/material';
import {ArrowBack, Category, FavoriteBorder, Share, ShoppingCart} from '@mui/icons-material';
import useBookDetails from "../../../hooks/useBookDetails.ts";

const ProductDetailsPage = () => {
    const navigate = useNavigate();
    const {id} = useParams();
    const {bookDetails} = useBookDetails(id);

    if (!bookDetails) {
        return <Box className='progress-box'><CircularProgress/></Box>;
    }

    // const addToCart = () => {
    //     shoppingCartRepository
    //         .addToCart(id)
    //         .then(() => console.log(`Successfully added product with ID ${id} to card.`))
    //         .catch((error) => console.log(error));
    // };


    return (
        <Box>
            <Breadcrumbs aria-label='breadcrumb' sx={{mb: 3}}>
                <Link to='/products' style={{textDecoration: 'none', color: 'inherit'}}
                      onMouseEnter={e => (e.currentTarget.style.textDecoration = 'underline')}
                      onMouseLeave={e => (e.currentTarget.style.textDecoration = 'none')}
                >
                    Books
                </Link>
                <Typography color='text.primary'>{bookDetails.name}</Typography>
            </Breadcrumbs>

            <Paper elevation={2} sx={{p: 4, borderRadius: 4}}>
                <Grid container spacing={4}>
                    {/*<Grid size={{xs: 12, md: 3}}>*/}
                    {/*    <Box sx={{*/}
                    {/*        display: 'flex',*/}
                    {/*        justifyContent: 'center',*/}
                    {/*        mb: 4,*/}
                    {/*        bgcolor: 'background.paper',*/}
                    {/*        p: 3,*/}
                    {/*        borderRadius: 3,*/}
                    {/*        boxShadow: 1*/}
                    {/*    }}>*/}
                    {/*        <Avatar*/}
                    {/*            src='/placeholder-product.jpg'*/}
                    {/*            variant='rounded'*/}
                    {/*            sx={{width: '100%', height: 'auto', objectFit: 'contain'}}*/}
                    {/*        />*/}
                    {/*    </Box>*/}
                    {/*</Grid>*/}

                    <Grid size={{xs: 12, md: 9}}>
                        <Box sx={{mb: 3}}>
                            <Typography variant='h3' gutterBottom sx={{fontWeight: 600}}>
                                {bookDetails.name}
                            </Typography>

                            <Typography variant='h4' color='primary.main' sx={{mb: 3}}>
                                {bookDetails.author.name} {bookDetails.author.surname}
                            </Typography>

                            <Typography variant='subtitle1' sx={{mb: 3}}>
                                {bookDetails.availableCopies} piece(s) available
                            </Typography>

                            <Typography variant='body1' sx={{mb: 3}}>
                                {bookDetails.state}
                            </Typography>

                            <Stack direction='row' spacing={1} sx={{mb: 3}}>
                                <Chip
                                    icon={<Category/>}
                                    label={bookDetails.category}
                                    color='primary'
                                    variant='outlined'
                                    sx={{p: 2}}
                                />
                            </Stack>
                        </Box>
                    </Grid>

                    <Grid size={12} sx={{display: 'flex', justifyContent: 'space-between'}}>
                        <Stack direction='row' spacing={2}>
                            <Button variant='contained' color='primary' startIcon={<ShoppingCart/>} size='large'>
                                Add to Cart
                            </Button>
                            <Button variant='outlined' color='secondary' startIcon={<FavoriteBorder/>}>
                                Wishlist
                            </Button>
                            <Button variant='outlined' startIcon={<Share/>}>
                                Share
                            </Button>
                        </Stack>
                        <Button variant='outlined' startIcon={<ArrowBack/>} onClick={() => navigate('/books')}>
                            Back to Books
                        </Button>
                    </Grid>
                </Grid>
            </Paper>
        </Box>
    );
};

export default ProductDetailsPage;