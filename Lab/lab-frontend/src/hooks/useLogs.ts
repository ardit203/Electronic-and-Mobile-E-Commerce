import {useEffect, useState, useCallback} from 'react';
import type {AuthLog} from "../api/types/user.ts";
import userApi from "../api/userApi.ts";


const useLogs = () => {
    const [logs, setLogs] = useState<AuthLog[]>([]);
    const [loading, setLoading] = useState<boolean>(true);
    const [error, setError] = useState<Error | null>(null);

    const fetch = useCallback(async () => {
        setLoading(true);

        try {
            const response = await userApi.logs();
            setLogs(response.data);
            setError(null);
            console.log(response.data)
        } catch (err) {
            setError(err instanceof Error ? err : new Error('An unknown error occurred.'));
        } finally {
            setLoading(false);
        }
    }, []);


    // const onEdit = useCallback(async (id: number, data: AuthLogFormData) => {
    //     await userApi.update(id.toString(), data);
    //     await fetch();
    // }, [fetch]);

    const onDelete = useCallback(async (id: number) => {
        await userApi.deleteById(id.toString());
        await fetch();
    }, [fetch]);


    useEffect(() => {
        void fetch();
    }, [fetch]);

    return {logs, loading, error, fetch, onDelete};
};

export default useLogs;