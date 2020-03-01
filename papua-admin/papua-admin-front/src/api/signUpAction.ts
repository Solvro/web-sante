import {RegistrationState} from "../components/signup.component";
import axios from 'axios';

export function signUp (data: RegistrationState) {
    return axios.post('/user/signup', data)
        .then(res => {
            return res;
        });
}
