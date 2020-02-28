import {LoginState} from "../components/signin.component";
import axios from 'axios';
import setAuthorizationToken from "../utils/setAuthorizationToken";
import {JWT_REFRESH_TOKEN, JWT_TOKEN, USERNAME} from "../utils/constants";


export function login (data: LoginState) {
    return axios.post('/auth/signin', data)
        .then(res => {
            const {username, accessToken, refreshToken} = res.data;
            console.log(accessToken);   //to delete
            localStorage.setItem(JWT_TOKEN, accessToken);
            localStorage.setItem(JWT_REFRESH_TOKEN, refreshToken);
            localStorage.setItem(USERNAME, username);
            setAuthorizationToken();
        });
}

export function logout () {
    localStorage.clear();
    return axios.get('/');
}

