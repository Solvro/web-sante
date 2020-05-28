import axios from 'axios';

export function uploadFile (data: FormData) {
    return axios.post('/survey/upload', data)
        .then(res => {
            return res;
        });
}
