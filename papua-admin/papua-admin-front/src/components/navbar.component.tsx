import React, {Component} from "react";
import {Link} from "react-router-dom";
import {ROLE_ADMIN, USERNAME} from "../types/constants";
import isSignedIn from "../utils/isSignedIn";
import {logout} from "../api/authActions";
import isUserHasRole from "../utils/isUserHasRole";

export default class NavbarComponent extends Component {

    onClick = () => {
        logout()
            .then(() => window.location.replace('/signin'));
    };

    render() {
        return (
            <div className="row">
                <nav>
                    <div className="nav-wrapper col s8 offset-s2">
                        <Link to="/" className="brand-logo">Logo</Link>
                        {isSignedIn() ?
                            (
                                <ul id="nav-mobile" className="right hide-on-med-and-down">
                                    <li><Link to="/me">Me</Link></li>
                                    <li><Link to="/upload">Upload</Link></li>
                                    { isUserHasRole(ROLE_ADMIN) && <li><Link to="/signup">Register new user</Link></li> }
                                    <li><a onClick={this.onClick}>Sign out {sessionStorage.getItem(USERNAME)}</a></li>
                                </ul>
                            ) : (
                                <ul id="nav-mobile" className="right hide-on-med-and-down">
                                    <li><Link to="/signin">Sign in</Link></li>
                                </ul>
                            )
                        }
                    </div>
                </nav>
            </div>
        )
    }
}
