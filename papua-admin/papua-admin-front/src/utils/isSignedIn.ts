import axios from "axios";

const isSignedIn = (): boolean => {
    return !!axios.defaults.headers.common['Authorization'];
};

export default isSignedIn;
