import axios from 'axios';

export function getInfoAboutMe () {
    return axios.get('/auth/me')
        .then(res => {
            return res;
        });
}
