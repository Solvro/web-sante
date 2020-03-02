import React, {Component} from "react";
import {RouteComponentProps} from "react-router-dom";

export default class Home extends Component<RouteComponentProps, {}> {
    render() {
        return (
            <div className='container'>
                <h3>Home</h3>
            </div>
        )
    }
}

