import React, {Component} from "react";
import {RouteComponentProps} from "react-router-dom";
import axios from 'axios';

export default class Home extends Component<RouteComponentProps, {}> {
    componentDidMount(): void {
        axios.get('/auth/me')
            .catch(reason => {
                console.log(reason);
                sessionStorage.clear();
            });
    }
    render() {
        return (
            <div className='component'>
                <h3>Home</h3>
            </div>
        )
    }
}

