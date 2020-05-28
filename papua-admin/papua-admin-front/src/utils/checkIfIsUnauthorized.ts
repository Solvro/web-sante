import {AxiosError} from "axios";
import {UNAUTHORIZED_STATUS_CODE} from "../types/constants";
import {LoggedInProps} from "../App";

const checkIfIsUnauthorized = (reason: AxiosError, props: LoggedInProps) => {
    if (reason.response!.status === UNAUTHORIZED_STATUS_CODE) {
        sessionStorage.clear();
        props.setLoggedIn(false);
    }
};

export default checkIfIsUnauthorized;
