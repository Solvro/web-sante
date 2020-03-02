import jwt_decode from "jwt-decode";
import {JWT_TOKEN} from "../types/constants";
import isSignedIn from "./isSignedIn";
import {User} from "../types/user";

const isUserHasRole = (role: string): boolean => {
    if(isSignedIn()){
        const user: User = jwt_decode(sessionStorage.getItem(JWT_TOKEN) as string);
        return user.roles.includes(role);
    }
    return false;
};

export default isUserHasRole;
