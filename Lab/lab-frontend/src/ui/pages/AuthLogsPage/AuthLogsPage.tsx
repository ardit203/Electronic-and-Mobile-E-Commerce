import './AuthLogsPage.css';
import {Box, CircularProgress} from '@mui/material';
import useLogs from "../../../hooks/useLogs.ts";
import AuthLogGrid from "../../components/auth/AuthLogGrid/AuthLogGrid.tsx";

const AuthLogsPage = () => {
    const {logs, loading, onDelete} = useLogs();


    return (
        <Box className='books-box'>
            {loading && (
                <Box className='progress-box'>
                    <CircularProgress/>
                </Box>
            )}
            {!loading &&
                <>
                    <AuthLogGrid
                        logs={logs}
                        onDelete={onDelete}
                    />
                </>
            }
        </Box>

    );
};

export default AuthLogsPage;