import React, {Component} from "react";
import {Link} from "react-router-dom";
import {ROLE_ADMIN, USERNAME} from "../types/constants";
import {logout} from "../api/authActions";
import isUserHasRole from "../utils/isUserHasRole";
import {LoggedInProps} from "../App";

interface NavbarProps extends LoggedInProps{
    loggedIn?: boolean
}

export default class Navbar extends Component<NavbarProps, {}> {

    onClick = () => {
        logout()
            .then(() => this.props.setLoggedIn(false));
    };

    render() {
        return (
            <div className="row">
                <nav>
                    <div className="nav-wrapper col s8 offset-s2">
                        {this.props.loggedIn ?
                            (
                                <ul id="nav-mobile" className="right hide-on-med-and-down">
                                    <li><Link to="/">Me</Link></li>
                                    <li><Link to="/reset">Change password</Link></li>
                                    <li><Link to="/upload">Upload</Link></li>
                                    { isUserHasRole(ROLE_ADMIN) && <li><Link to="/signup">Register new user</Link></li> }
                                    { isUserHasRole(ROLE_ADMIN) && <li><Link to="/generate">Generate password for user</Link></li> }
                                    <li><Link to="/" onClick={this.onClick}>Sign out {sessionStorage.getItem(USERNAME)}</Link></li>
                                </ul>
                            ) : (
                                <ul id="nav-mobile" className="right hide-on-med-and-down">
                                    <li><Link to="/">Sign in</Link></li>
                                </ul>
                            )
                        }
                    </div>
                </nav>
            </div>
        )
    }
}
