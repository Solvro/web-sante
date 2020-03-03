import React, {Component} from "react";
import {getInfoAboutMe} from "../api/accountActions";
import {AxiosError, AxiosResponse} from "axios";
import Error from "./error.component";
import {LoggedInProps} from "../App";
import {UNAUTHORIZED_STATUS_CODE} from "../types/constants";

export interface MeState {
    user?: {
        username: string,
        roles: string[]
    },
    errorMessage?: string
}


export default class Me extends Component<LoggedInProps, MeState>{

    _isMounted = false;

    state: MeState = {
        user: undefined,
        errorMessage: undefined
    };

    componentDidMount(): void {
        this._isMounted = true;

        getInfoAboutMe()
            .then((res: AxiosResponse) => {
                if(this._isMounted){
                    this.setState({
                        user: res.data as { username: string, roles: string[] }
                    })
                }
            })
            .catch((reason: AxiosError) => {
                if (reason.response!.status === UNAUTHORIZED_STATUS_CODE){
                    sessionStorage.clear();
                    this.props.setLoggedIn(false);
                }

                if(this._isMounted){
                    this.setState({
                        errorMessage: reason.response!.data.message
                    })
                }
            });
    }

    componentWillUnmount(): void {
        this._isMounted = false;
    }

    render() {
        if(!this.state.errorMessage) {
            return (
                <div className="container">
                    <div className="row">
                        <div className="col s8 offset-s2 red lighten-1 white-text center">
                            <h4>Info about me</h4>
                        </div>
                        <div className="col s6 offset-s3 ">
                            <div className="collection with-header">
                                <li className="collection-header">
                                    <h5>Login: {this.state.user && this.state.user.username}</h5></li>
                            </div>

                        </div>
                        <div className="col s6 offset-s3">
                            <ul className="collection with-header">
                                <li className="collection-header"><h5>Roles</h5></li>
                                {this.state.user && (
                                    this.state.user.roles.map(role => {
                                        return <li key={role} className="collection-item">{role}</li>
                                    })
                                )}
                            </ul>
                        </div>
                    </div>
                </div>
            )
        } else {
            return (
                <div className="container">
                    <Error message={this.state.errorMessage}/>
                </div>
            )
        }
    }
}
