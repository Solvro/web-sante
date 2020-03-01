import {LoginState} from "../components/signin.component";
import axios from 'axios';
import setAuthorizationToken from "../utils/setAuthorizationToken";
import {JWT_REFRESH_TOKEN, JWT_TOKEN, USERNAME} from "../utils/constants";


export function login (data: LoginState) {
    return axios.post('/auth/signin', data)
        .then(res => {
            const {username, accessToken, refreshToken} = res.data;
            sessionStorage.setItem(JWT_TOKEN, accessToken);
            sessionStorage.setItem(JWT_REFRESH_TOKEN, refreshToken);
            sessionStorage.setItem(USERNAME, username);
            setAuthorizationToken();
        });
}

export function logout () {
    sessionStorage.clear();
    return axios.get('/');
}

