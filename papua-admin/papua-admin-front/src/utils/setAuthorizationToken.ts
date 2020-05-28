import axios from 'axios';
import {JWT_TOKEN} from "../types/constants";

const setAuthorizationToken = (): void => {
    const token = sessionStorage.getItem(JWT_TOKEN);
    if (token) {
        axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;
    } else {
        delete axios.defaults.headers.common['Authorization'];
    }
};

export default setAuthorizationToken;
