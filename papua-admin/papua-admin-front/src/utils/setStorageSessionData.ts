import {AxiosResponse} from "axios";
import {JWT_REFRESH_TOKEN, JWT_TOKEN, USERNAME} from "../types/constants";

const setStorageSessionData = (res: AxiosResponse) => {
    const {username, accessToken, refreshToken} = res.data;

    sessionStorage.setItem(JWT_TOKEN, accessToken);
    sessionStorage.setItem(JWT_REFRESH_TOKEN, refreshToken);
    sessionStorage.setItem(USERNAME, username);
};

export default setStorageSessionData;
