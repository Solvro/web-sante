import axios from 'axios';

export function getInfoAboutMe () {
    return axios.get('/auth/me')
        .then(res => {
            return res;
        });
}

export function changePassword (data: {data: string}) {
    return axios.put('/user/reset', data)
        .then(res => {
            return res;
        });
}
