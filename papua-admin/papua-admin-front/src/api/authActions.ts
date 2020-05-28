import {LoginState} from "../components/signin.component";
import axios from 'axios';


export function login(data: LoginState) {
    return axios.post('/auth/signin', data)
        .then(res => {
            return res
        });
}

export function logout() {
    sessionStorage.clear();
    return axios.get('/');
}

