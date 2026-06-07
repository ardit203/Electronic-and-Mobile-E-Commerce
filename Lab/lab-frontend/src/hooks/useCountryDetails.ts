import {useCallback, useEffect, useState} from 'react';
import type {Country} from "../api/types/country.ts";
import countryApi from "../api/countryApi.ts";


const useCountryDetails = (id?: string) => {
    const [countryDetails, setCountryDetails] = useState<Country | null>(null);
    const [loading, setLoading] = useState<boolean>(false);
    const [error, setError] = useState<Error | null>(null);

    const fetch = useCallback(async () => {
        if (!id) {
            return;
        }

        setLoading(true);

        try {
            const response = await countryApi.findById(id);
            setCountryDetails(response.data);
            setError(null);
        } catch (err) {
            setError(err instanceof Error ? err : new Error('An unknown error occurred.'));
        } finally {
            setLoading(false);
        }
    }, [id]);

    useEffect(() => {
        void fetch();
    }, [fetch]);

    return {countryDetails, loading, error};
};

export default useCountryDetails;