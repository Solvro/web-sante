import {RegistrationState} from "../components/signup.component";
import axios from 'axios';

export function signUp (data: RegistrationState) {
    return axios.post('/user/signup', data)
        .then(res => {
            return res;
        });
}

export function generatePassword (data: {data: string}) {
    return axios.put('/user/generate', data)
        .then(res => {
            return res;
        });
}
