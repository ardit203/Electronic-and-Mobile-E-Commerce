import useAuth from "../../../../hooks/useAuth.ts";
import {useState} from "react";
import {Box, Button, Card, CardActions, CardContent, Typography} from "@mui/material";
import InfoIcon from "@mui/icons-material/Info";
import EditIcon from "@mui/icons-material/Edit";
import DeleteIcon from "@mui/icons-material/Delete";
import DeleteAuthLogDialog from "../DeleteAuthLogDialog/DeleteAuthLogDialog.tsx";
import type {AuthLog} from "../../../../api/types/user.ts";

interface AuthLogProps {
    log: AuthLog;
    onDelete: (id: number) => Promise<void>;
}

const AuthLogCard = ({log, onDelete}: AuthLogProps) => {
    const {user} = useAuth();
    const isAdmin = user?.roles.includes('ROLE_ADMINISTRATOR') ?? false;


    const [deleteAuthLogDialogOpen, setDeleteAuthLogDialogOpen] = useState<boolean>(false);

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
                    <Typography variant='h5'>{log.username}</Typography>
                    <Typography variant='subtitle1' sx={{flexGrow: 1}}>{log.token}</Typography>
                    <Typography variant='h6' sx={{textAlign: 'right'}}>${log.issuedAt}</Typography>
                    <Typography variant='body2' sx={{textAlign: 'left'}}>{log.expiredAt}
                        available</Typography>
                </CardContent>
                <CardActions sx={{justifyContent: 'space-between'}}>
                    <Button
                        startIcon={<InfoIcon/>}
                    >
                        Info
                    </Button>
                    <Box>
                            <Button
                                startIcon={<DeleteIcon/>}
                                color='error'
                                onClick={() => setDeleteAuthLogDialogOpen(true)}
                            >
                                Delete
                            </Button>
                    </Box>
                </CardActions>
            </Card>

            <DeleteAuthLogDialog
                log={log}
                open={deleteAuthLogDialogOpen}
                onClose={() => setDeleteAuthLogDialogOpen(false)}
                onDelete={handleDelete}
            />
        </>
    );
};

export default AuthLogCard;