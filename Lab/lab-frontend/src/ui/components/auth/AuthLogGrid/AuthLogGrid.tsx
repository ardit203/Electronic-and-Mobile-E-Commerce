import {Grid} from '@mui/material';
import type {AuthLog} from "../../../../api/types/user.ts";
import AuthLogCard from "../AuthLogCard/AuthLogCard.tsx";


interface AuthLogGridProps {
    logs: AuthLog[];
    onDelete: (id: number) => Promise<void>;
}

const AuthLogGrid = ({logs, onDelete}: AuthLogGridProps) => {
    return (
        <Grid container spacing={{xs: 2, md: 3}}>
            {logs.map((log) => (
                <Grid key={log.id} size={{xs: 12, sm: 6, md: 4, lg: 3}}>
                    <AuthLogCard log={log} onDelete={onDelete}/>
                </Grid>
            ))}
        </Grid>
    );
};

export default AuthLogGrid;